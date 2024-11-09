package coms309_roundtrip.personalGoal;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonalGoalRepository extends JpaRepository<PersonalGoal, Long> {
    Optional<PersonalGoal> findByUserId(Long userId);
}
