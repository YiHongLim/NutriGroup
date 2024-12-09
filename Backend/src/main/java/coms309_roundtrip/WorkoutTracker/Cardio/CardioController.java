package coms309_roundtrip.WorkoutTracker.Cardio;

import coms309_roundtrip.WorkoutTracker.Service.CardioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cardio")
public class CardioController {

    @Autowired
    private CardioService cardioService;

    @GetMapping("/workout/{workoutId}")
    public ResponseEntity<List<Cardio>> getCardioByWorkoutId(@PathVariable Long workoutId) {
        List<Cardio> cardio = cardioService.getCardioByWorkoutId(workoutId);
        return ResponseEntity.ok(cardio);
    }

    @PostMapping
    public ResponseEntity<Cardio> addCardio(@RequestBody Cardio cardio) {
        Cardio newCardio = cardioService.addCardio(cardio);
        return ResponseEntity.ok(newCardio);
    }

    @PostMapping("/edit/{cardioId}")
    public ResponseEntity<Cardio> editCardio(@PathVariable Long cardioId, @RequestBody Cardio updatedCardio) {
        Cardio cardio = cardioService.editCardio(cardioId, updatedCardio);
        return ResponseEntity.ok(cardio);
    }

    @DeleteMapping("/{cardioId}")
    public void deleteCardio(@PathVariable Long cardioId) {
        cardioService.deleteCardio(cardioId);
    }
}
