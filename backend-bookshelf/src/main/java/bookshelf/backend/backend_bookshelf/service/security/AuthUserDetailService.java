package gymhabits.backend.backend_gym_habits.service.security;

import gymhabits.backend.backend_gym_habits.dto.*;
import gymhabits.backend.backend_gym_habits.exceptions.InvalidCodeException;
import gymhabits.backend.backend_gym_habits.exceptions.UserAlreadyExist;
import gymhabits.backend.backend_gym_habits.model.AuthUser;
import gymhabits.backend.backend_gym_habits.model.User;
import gymhabits.backend.backend_gym_habits.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .map(AuthUser::new)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }


}