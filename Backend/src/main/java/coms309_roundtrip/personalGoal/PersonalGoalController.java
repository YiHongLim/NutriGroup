package coms309_roundtrip.personalGoal;

import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users/{userId}/personalGoals")
public class PersonalGoalController {

    @Autowired
    private PersonalGoalRepository personalGoalRepository;

    @Autowired
    private UserRepository userRepository;

    // Retrieve all goals
    @GetMapping("/all")
    public ResponseEntity<List<PersonalGoal>> getAllGoals() {
        return ResponseEntity.ok(personalGoalRepository.findAll());
    }

    @GetMapping("/all/{userId}")
    public ResponseEntity<List<PersonalGoal>> getAllGoalsByUserId(@PathVariable Long userId) {
        Optional<ApplicationUser> user = userRepository.findById(userId);
        if (user.isPresent()) {
            List<PersonalGoal> goals = personalGoalRepository.findByUser(user.get());
            return ResponseEntity.ok(goals);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    // Retrieve goals for a user
    @GetMapping
    public ResponseEntity<PersonalGoal> getGoals(@PathVariable Long userId) {
        Optional<PersonalGoal> goal = personalGoalRepository.findByUserId(userId);
        return goal.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Create a new goal for a user
    @PostMapping
    public ResponseEntity<String> createGoal(@PathVariable Long userId, @RequestBody PersonalGoal goal) {
        Optional<ApplicationUser> user = userRepository.findById(userId);
        if (user.isPresent()) {
            if (personalGoalRepository.findByUserId(userId).isPresent()) {
                return ResponseEntity.badRequest().body("User already has a personal goal");
            }
            goal.setUser(user.get());
            personalGoalRepository.save(goal);
            return new ResponseEntity<>("Goals created successfully", HttpStatus.CREATED);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping
    public ResponseEntity<String> updateGoal(@PathVariable Long userId, @RequestBody PersonalGoal goalDetails) {
        Optional<PersonalGoal> goal = personalGoalRepository.findByUserId(userId);
        if (goal.isPresent()) {
            PersonalGoal updatedGoal = goal.get();
            updatedGoal.setCalorieGoal(goalDetails.getCalorieGoal());
            updatedGoal.setProteinGoal(goalDetails.getProteinGoal());
            updatedGoal.setCarbGoal(goalDetails.getCarbGoal());
            updatedGoal.setFatGoal(goalDetails.getFatGoal());
            personalGoalRepository.save(updatedGoal);
            return ResponseEntity.ok("Goal updated successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping
    public ResponseEntity<String> deleteGoal(@PathVariable Long userId) {
        Optional<PersonalGoal> goal = personalGoalRepository.findByUserId(userId);
        if (goal.isPresent()) {
            personalGoalRepository.delete(goal.get());
            return ResponseEntity.ok("Goal deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
