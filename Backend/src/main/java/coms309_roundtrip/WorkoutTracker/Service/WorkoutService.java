package coms309_roundtrip.WorkoutTracker.Service;

import coms309_roundtrip.WorkoutTracker.Workout.Workout;
import coms309_roundtrip.WorkoutTracker.Workout.WorkoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkoutService {

    @Autowired
    private WorkoutRepository workoutRepository;

    public List<Workout> getWorkoutsByUserId(Long userId) {
        return workoutRepository.findByUserId(userId);
    }

    public Workout createWorkout(Workout workout) {
        return workoutRepository.save(workout);
    }

    public Workout editWorkout(Long workoutId, Workout updatedWorkout) {
        Optional<Workout> existingWorkout = workoutRepository.findById(workoutId);
        if (existingWorkout.isPresent()) {
            Workout workout = existingWorkout.get();
            workout.setName(updatedWorkout.getName());
            workout.setDate(updatedWorkout.getDate());
            workout.setCaloriesBurnt(updatedWorkout.getCaloriesBurnt());
            workout.setCardioActivities(updatedWorkout.getCardioActivities());
            workout.setWeightliftingActivities(updatedWorkout.getWeightliftingActivities());
            return workoutRepository.save(workout);
        }
        throw new RuntimeException("Workout not found");
    }

    public void deleteWorkout(Long workoutId) {
        if (workoutRepository.existsById(workoutId)) {
            workoutRepository.deleteById(workoutId);
        } else {
            throw new RuntimeException("Workout not found");
        }
    }
}
