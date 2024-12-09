package coms309_roundtrip.WorkoutTracker.Weightlifting;

import coms309_roundtrip.WorkoutTracker.Service.WeightliftingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weightlifting")
public class WeightliftingController {

    @Autowired
    private WeightliftingService weightliftingService;

    @GetMapping("/workout/{workoutId}")
    public ResponseEntity<List<Weightlifting>> getWeightliftingByWorkoutId(@PathVariable Long workoutId) {
        List<Weightlifting> weightlifting = weightliftingService.getWeightliftingByWorkoutId(workoutId);
        return ResponseEntity.ok(weightlifting);
    }

    @PostMapping
    public ResponseEntity<Weightlifting> addWeightlifting(@RequestBody Weightlifting weightlifting) {
        Weightlifting newWeightlifting = weightliftingService.addWeightlifting(weightlifting);
        return ResponseEntity.ok(newWeightlifting);
    }

    @PutMapping("/edit/{weightliftingId}")
    public ResponseEntity<Weightlifting> editWeightlifting(@PathVariable Long weightliftingId, @RequestBody Weightlifting updatedWeightlifting) {
        Weightlifting weightlifting = weightliftingService.editWeightlifting(weightliftingId, updatedWeightlifting);
        return ResponseEntity.ok(weightlifting);
    }

    @DeleteMapping("/{weightliftingId}")
    public void deleteWeightlifting(@PathVariable Long weightliftingId) {
        weightliftingService.deleteWeightlifting(weightliftingId);
    }

}
