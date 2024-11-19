package coms309_roundtrip.personalGoal;

import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(summary = "Retrieve all personal goals")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "All goals retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonalGoal.class)))
    })    @GetMapping("/all")
    public ResponseEntity<List<PersonalGoal>> getAllGoals() {
        return ResponseEntity.ok(personalGoalRepository.findAll());
    }

    @Operation(summary = "Retrieve personal goals for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User's goals retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonalGoal.class))),
            @ApiResponse(responseCode = "404", description = "User's goals not found", content = @Content)
    })    @GetMapping
    public ResponseEntity<PersonalGoal> getGoals(@PathVariable Long userId) {
        Optional<PersonalGoal> goal = personalGoalRepository.findByUserId(userId);
        return goal.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Create a new personal goal for a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Goal created successfully"),
            @ApiResponse(responseCode = "400", description = "User already has a personal goal", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })    @PostMapping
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

    @Operation(summary = "Update a user's personal goal")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Goal updated successfully"),
            @ApiResponse(responseCode = "404", description = "User's goals not found", content = @Content)
    })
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

    @Operation(summary = "Delete a user's personal goal")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Goal deleted successfully"),
            @ApiResponse(responseCode = "404", description = "User's goals not found", content = @Content)
    })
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
