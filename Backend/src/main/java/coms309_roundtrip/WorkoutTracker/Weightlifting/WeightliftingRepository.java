package coms309_roundtrip.WorkoutTracker.Weightlifting;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WeightliftingRepository extends JpaRepository<Weightlifting, Long> {
    List<Weightlifting> findAllByWorkoutId(Long workoutId);
}
