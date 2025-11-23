package gymhabits.backend.backend_gym_habits.model;

import jakarta.persistence.Entity;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@Builder
public class Avatar {
    private AvatarStatistics statistics;
}
