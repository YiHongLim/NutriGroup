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

    @GetMapping("/{weightliftingId}")
    public ResponseEntity<Optional<Weightlifting>> getWeightliftingById(@PathVariable Long weightliftingId) {
        Optional<Weightlifting> weightlifting = weightliftingService.getWeightliftingById(weightliftingId);
        return ResponseEntity.ok(weightlifting);
    }

    @PostMapping
    public ResponseEntity<Weightlifting> addWeightlifting(@RequestBody Weightlifting weightlifting) {
        Weightlifting newWeightlifting = weightliftingService.createWeightlifting(weightlifting);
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
