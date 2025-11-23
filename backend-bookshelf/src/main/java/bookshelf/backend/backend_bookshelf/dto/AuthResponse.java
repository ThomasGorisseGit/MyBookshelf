package gymhabits.backend.backend_gym_habits.dto;


import java.util.Date;

public record AuthResponse(String jwtToken, String authenticationName, Date expires) {
}
