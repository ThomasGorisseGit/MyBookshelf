package gymhabits.backend.backend_gym_habits.controller;

import gymhabits.backend.backend_gym_habits.dto.*;
import gymhabits.backend.backend_gym_habits.service.MailService;
import gymhabits.backend.backend_gym_habits.service.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/token")
    public AuthResponse login(@RequestBody AuthRequest authRequest) {
        return authService.authenticate(authRequest);
    }

    @PostMapping("/register")
    public VerificationResponse register(@RequestBody RegisterRequest registerRequest){
        return this.authService.createUser(registerRequest);
    }

    @PostMapping("/verify")
    public AuthResponse verification(@RequestBody VerificationRequest request){
        return  this.authService.verify(request);
    }

}