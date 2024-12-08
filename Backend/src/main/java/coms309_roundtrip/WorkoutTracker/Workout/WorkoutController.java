package coms309_roundtrip.WorkoutTracker.Workout;

import coms309_roundtrip.WorkoutTracker.Service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workout")
public class WorkoutController {

    @Autowired
    private WorkoutService workoutService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Workout>> getWorkoutsByUserId(@PathVariable Long userId) {
        List<Workout> workouts = workoutService.getWorkoutsByUserId(userId);
        return ResponseEntity.ok(workouts);
    }

    @PostMapping
    public ResponseEntity<Workout> createWorkout(Workout workout) {
        Workout workouts = workoutService.createWorkout(workout);
        return ResponseEntity.ok(workouts);
    }

    @PutMapping("/{workoutId}")
    public ResponseEntity<Workout> editWorkout(Long workoutId, Workout updatedWorkout) {
        Workout workout = workoutService.editWorkout(workoutId, updatedWorkout);
        return ResponseEntity.ok(workout);
    }

    @DeleteMapping("/{workoutId}")
    public ResponseEntity<Void> deleteWorkout(Long workoutId) {
        workoutService.deleteWorkout(workoutId);
        return ResponseEntity.ok().build();
    }
}
