package gymhabits.backend.backend_gym_habits.service.security;


import gymhabits.backend.backend_gym_habits.dto.*;
import gymhabits.backend.backend_gym_habits.exceptions.InvalidCodeException;
import gymhabits.backend.backend_gym_habits.exceptions.UserAlreadyExist;
import gymhabits.backend.backend_gym_habits.model.User;
import gymhabits.backend.backend_gym_habits.repository.UserRepository;
import gymhabits.backend.backend_gym_habits.service.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final MailService mailService;

    public VerificationResponse createUser(RegisterRequest registerRequest) throws UserAlreadyExist {
        if (this.userRepository.findByEmail(registerRequest.email()).isPresent() || this.userRepository.findByUsername(registerRequest.username()).isPresent()) {
            throw new UserAlreadyExist("email or email is already taken");
        }
        int code = new Random().nextInt(10000, 99999);
        User user = User.builder()
                .username(registerRequest.username())
                .password(encoder.encode(registerRequest.password()))
                .email(registerRequest.email())
                .active(Boolean.TRUE)
                .enable(Boolean.FALSE)
                .validationCode(code + "")
                .build();
        this.mailService.sendSimpleMessage(user.getEmail(),"Verify your code","Welcome to GymHabits, here is your validation code : "+code);
        this.userRepository.save(user);
        return new VerificationResponse(user.getEmail(), "Un email de vérification a été envoyé");
    }

    public AuthResponse authenticate(AuthRequest authRequest) throws UsernameNotFoundException{
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.email(), authRequest.password()));
        if (authentication.isAuthenticated()) {
            String token = this.jwtService.generateToken(authRequest.email());
            return new AuthResponse(token, authRequest.email(), this.jwtService.extractExpiration(token));
        } else {
            throw new UsernameNotFoundException("Impossible de trouver l'utilisateur " + authRequest.email());
        }
    }

    public AuthResponse verify(VerificationRequest request) throws UsernameNotFoundException, InvalidCodeException{
        Optional<User> optUser = this.userRepository.findByEmail(request.email());
        if(optUser.isEmpty()){
            throw new UsernameNotFoundException("Impossible de trouver un utilisateur avec l'email "+request.email());
        }
        User user = optUser.get();
        if(!user.getValidationCode().equals(request.code())){
            throw new InvalidCodeException("Le code fourni est invalide");
        }
        user.setEnable(true);
        this.userRepository.save(user);
        String token = this.jwtService.generateToken(user.getEmail());
        return new AuthResponse(
                token,
                user.getEmail(),
                this.jwtService.extractExpiration(token)
        );

    }
}
