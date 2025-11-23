package gymhabits.backend.backend_gym_habits.dto;

import gymhabits.backend.backend_gym_habits.model.User;

public record RegisterRequest(String username, String password, String email) {
}
