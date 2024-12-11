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

    @GetMapping("/{cardioId}")
    public ResponseEntity<Cardio> getCardioById(@PathVariable Long cardioId) {
        Cardio cardio = cardioService.getCardioById(cardioId).orElseThrow(() -> new RuntimeException("Cardio activity not found"));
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
