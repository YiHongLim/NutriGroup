package coms309_roundtrip.WorkoutTracker.Service;

import coms309_roundtrip.WorkoutTracker.Cardio.Cardio;
import coms309_roundtrip.WorkoutTracker.Cardio.CardioRepository;
import coms309_roundtrip.WorkoutTracker.Weightlifting.Weightlifting;
import coms309_roundtrip.WorkoutTracker.Weightlifting.WeightliftingRepository;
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

    @Autowired
    private WeightliftingRepository weightliftingRepository;

    @Autowired
    private CardioRepository cardioRepository;

    public Optional<Workout> getAllWorkoutsById(Long id) {
        return workoutRepository.findById(id);
    }

    public Workout getWorkoutById(Long id) {
        return workoutRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workout not found"));
    }

    public List<Workout> getWorkoutsByUserId(Long userId) {
        return workoutRepository.findByUserId(userId);
    }

    public Workout createWorkout(Workout workout) {
        return workoutRepository.save(workout);
    }

    // Add an existing weightlifting activity to a workout
    public Workout addWeightliftingToWorkout(Long workoutId, Long weightliftingId) {
        Workout workout = getWorkoutById(workoutId);
        Weightlifting weightlifting = weightliftingRepository.findById(weightliftingId)
                .orElseThrow(() -> new RuntimeException("Weightlifting activity not found"));

        workout.getWeightliftingActivities().add(weightlifting);
        return workoutRepository.save(workout);
    }

    // Add an existing cardio activity to a workout
    public Workout addCardioToWorkout(Long workoutId, Long cardioId) {
        Workout workout = getWorkoutById(workoutId);
        Cardio cardio = cardioRepository.findById(cardioId)
                .orElseThrow(() -> new RuntimeException("Cardio activity not found"));

        workout.getCardioActivities().add(cardio);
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
