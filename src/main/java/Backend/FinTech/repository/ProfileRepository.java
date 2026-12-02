package Backend.FinTech.repository;

import Backend.FinTech.entity.Profile;
import Backend.FinTech.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
    Optional<Profile> findByUser(Users user);
}