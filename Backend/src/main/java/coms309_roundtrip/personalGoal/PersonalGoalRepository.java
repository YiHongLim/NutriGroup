package coms309_roundtrip.personalGoal;

import coms309_roundtrip.user.ApplicationUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PersonalGoalRepository extends JpaRepository<PersonalGoal, Long> {
    Optional<PersonalGoal> findByUserId(Long userId);

    List<PersonalGoal> findByUser(ApplicationUser applicationUser);
}
