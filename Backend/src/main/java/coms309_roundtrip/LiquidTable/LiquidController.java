package coms309_roundtrip.LiquidTable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/liquidTracker")
public class LiquidController {

    @Autowired
    private LiquidRepository liquidRepository;

    // Add a new log
    @PostMapping("/add")
    public ResponseEntity<Liquid> addLog(@RequestBody Liquid log) {
        log.setDate(LocalDate.now()); // Automatically set today's date
        Liquid savedLog = liquidRepository.save(log);
        return ResponseEntity.ok(savedLog);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Liquid>> getLogsForUser(@PathVariable Long userId) {
        List<Liquid> logs = liquidRepository.findByUserId(userId);
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/user/{userId}/date/{date}")
    public ResponseEntity<List<Liquid>> getLogsForUserByDate(@PathVariable Long userId, @PathVariable String date) {
        LocalDate logDate = LocalDate.parse(date);
        List<Liquid> logs = liquidRepository.findByUserIdAndDate(userId, logDate);
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<Liquid>> getLogsForUserByDate(@PathVariable String date) {
        LocalDate logDate = LocalDate.parse(date);
        List<Liquid> logs = liquidRepository.findByDate(logDate);
        return ResponseEntity.ok(logs);
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<Liquid> editLog(@PathVariable Long id, @RequestBody Liquid updatedLog) {
        Optional<Liquid> existingLog = liquidRepository.findById(id);
        if (existingLog.isPresent()) {
            Liquid log = existingLog.get();
            log.setAmountInMilliliters(updatedLog.getAmountInMilliliters());
            log.setDate(updatedLog.getDate() != null ? updatedLog.getDate() : log.getDate()); // Optional: Allow date edits
            liquidRepository.save(log);
            return ResponseEntity.ok(log);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteLog(@PathVariable Long id) {
        Optional<Liquid> existingLog = liquidRepository.findById(id);
        if (existingLog.isPresent()) {
            liquidRepository.deleteById(id);
            return ResponseEntity.ok("Log with ID " + id + " has been deleted.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
