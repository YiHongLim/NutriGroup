package coms309_roundtrip.WorkoutTracker.Cardio;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CardioRepository extends JpaRepository<Cardio, Long> {
    List<Cardio> findByWorkoutId(Long workoutId);
}
