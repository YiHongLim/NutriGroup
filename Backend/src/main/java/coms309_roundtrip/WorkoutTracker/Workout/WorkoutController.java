package coms309_roundtrip.WorkoutTracker.Workout;

import coms309_roundtrip.WorkoutTracker.Service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/workout")
public class WorkoutController {

    @Autowired
    private WorkoutService workoutService;

//    @GetMapping("/{id}")
//    public ResponseEntity<Optional<Workout>> getAllWorkoutsById(@PathVariable Long id) {
//        Optional<Workout> workouts = workoutService.getAllWorkoutsById(id);
//        return ResponseEntity.ok(workouts);
//    }

    @GetMapping("/{id}")
    public ResponseEntity<Workout> getWorkoutById(@PathVariable Long id) {
        Workout workout = workoutService.getWorkoutById(id);
        return ResponseEntity.ok(workout);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Workout>> getWorkoutsByUserId(@PathVariable Long userId) {
        List<Workout> workouts = workoutService.getWorkoutsByUserId(userId);
        return ResponseEntity.ok(workouts);
    }

    @PostMapping
    public ResponseEntity<Workout> createWorkout(@RequestBody Workout workout) {
        Workout workouts = workoutService.createWorkout(workout);
        return ResponseEntity.ok(workouts);
    }

    // Add existing weightlifting to a workout
    @PutMapping("/{workoutId}/add-weightlifting/{weightliftingId}")
    public ResponseEntity<Workout> addWeightliftingToWorkout(@PathVariable Long workoutId, @PathVariable Long weightliftingId) {
        Workout updatedWorkout = workoutService.addWeightliftingToWorkout(workoutId, weightliftingId);
        return ResponseEntity.ok(updatedWorkout);
    }

    // Add existing cardio to a workout
    @PutMapping("/{workoutId}/add-cardio/{cardioId}")
    public ResponseEntity<Workout> addCardioToWorkout(@PathVariable Long workoutId, @PathVariable Long cardioId) {
        Workout updatedWorkout = workoutService.addCardioToWorkout(workoutId, cardioId);
        return ResponseEntity.ok(updatedWorkout);
    }

    @PutMapping("/{workoutId}")
    public ResponseEntity<Workout> editWorkout(@PathVariable Long workoutId, @RequestBody Workout updatedWorkout) {
        Workout workout = workoutService.editWorkout(workoutId, updatedWorkout);
        return ResponseEntity.ok(workout);
    }

    @DeleteMapping("/{workoutId}")
    public ResponseEntity<Void> deleteWorkout(@PathVariable Long workoutId) {
        workoutService.deleteWorkout(workoutId);
        return ResponseEntity.ok().build();
    }
}
