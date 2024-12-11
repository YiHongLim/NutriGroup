package coms309_roundtrip.WorkoutTracker.Workout;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    List<Workout> findByUserId(Long userId);

    Collection<Object> findByNameAndUserId(String workoutName, Long id);

    List<Workout> getWorkoutById(Long workoutId);
}
