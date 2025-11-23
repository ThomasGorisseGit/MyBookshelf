package gymhabits.backend.backend_gym_habits.model;

import jakarta.persistence.Entity;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@Builder
public class AvatarStatistics {
    private Double chest;
    private Double back;
    private Double arms;
    private Double legs;
    private Double core;
}
