package coms309_roundtrip.WorkoutTracker.Weightlifting;

import coms309_roundtrip.WorkoutTracker.Service.WeightliftingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/weightlifting")
public class WeightliftingController {

    @Autowired
    private WeightliftingService weightliftingService;

    @GetMapping
    public ResponseEntity<List<Weightlifting>> getAllWeightlifting() {
        List<Weightlifting> weightlifting = weightliftingService.getAllWeightlifting();
        return ResponseEntity.ok(weightlifting);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Weightlifting>> getWeightliftingByUserId(@PathVariable Long userId) {
        List<Weightlifting> weightliftingActivities = weightliftingService.getWeightliftingByUserId(userId);
        return ResponseEntity.ok(weightliftingActivities);
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<Weightlifting> addWeightlifting(@RequestBody Weightlifting weightlifting, @PathVariable Long userId) {
        Weightlifting newWeightlifting = weightliftingService.createWeightlifting(weightlifting, userId);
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
