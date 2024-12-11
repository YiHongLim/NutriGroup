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

    @GetMapping
    public ResponseEntity<List<Cardio>> getAllCardio() {
        List<Cardio> cardio = cardioService.getAllCardio();
        return ResponseEntity.ok(cardio);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Cardio>> getCardioByUserId(@PathVariable Long userId) {
        List<Cardio> cardio = cardioService.getCardioByUserId(userId);
        return ResponseEntity.ok(cardio);
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<Cardio> createCardio(@RequestBody Cardio cardio, @PathVariable Long userId) {
        Cardio newCardio = cardioService.createCardio(cardio, userId);
        return ResponseEntity.ok(newCardio);
    }

    @PutMapping("/edit/{cardioId}")
    public ResponseEntity<Cardio> editCardio(@PathVariable Long cardioId, @RequestBody Cardio updatedCardio) {
        Cardio cardio = cardioService.editCardio(cardioId, updatedCardio);
        return ResponseEntity.ok(cardio);
    }

    @DeleteMapping("/{cardioId}")
    public void deleteCardio(@PathVariable Long cardioId) {
        cardioService.deleteCardio(cardioId);
    }
}
