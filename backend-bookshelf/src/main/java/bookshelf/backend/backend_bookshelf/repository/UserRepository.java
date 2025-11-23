package gymhabits.backend.backend_gym_habits.repository;

import gymhabits.backend.backend_gym_habits.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByUsername(String nickname);
    Optional<User> findByEmail(String email);
}