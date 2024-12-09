package coms309_roundtrip.user;

import coms309_roundtrip.socialMedia.comments.Comment;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Operation(summary = "List all users")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found all users",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApplicationUser.class)))
    })
    @GetMapping()
    public ResponseEntity<List<ApplicationUser>> listAllUsers() {
        List<ApplicationUser> applicationUsers = userRepository.findAll();
        return ResponseEntity.ok(applicationUsers);
    }

    @Operation(summary = "Get user by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApplicationUser.class))),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApplicationUser> getUserById(@PathVariable Long id) {
        Optional<ApplicationUser> user = userRepository.findById(id);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Operation(summary = "Get user by username")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApplicationUser.class))),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @GetMapping("/username/{username}")
    public ResponseEntity<ApplicationUser> getUserByUsername(@PathVariable String username) {
        Optional<ApplicationUser> user = Optional.ofNullable(userRepository.findByUsername(username));
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Operation(summary = "Log in a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User logged in successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApplicationUser.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content)
    })
    @GetMapping("/login")
    public ResponseEntity<ApplicationUser> loginUser(@RequestParam String username, @RequestParam String password) {
        Optional<ApplicationUser> user = Optional.ofNullable(userRepository.findByUsername(username));
        if (user.isPresent()) {
            // Check if the password matches
            if (passwordEncoder.matches(password, user.get().getPassword())) {
                ApplicationUser userResponse = new ApplicationUser();
                userResponse.setId(user.get().getId());
                userResponse.setUsername(user.get().getUsername());
                userResponse.setPassword(user.get().getPassword());  // Return password for testing purposes (NOT recommended in production)
                userResponse.setEmail(user.get().getEmail());
                return ResponseEntity.ok(userResponse);
            } else {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    /**
     * Handles HTTP POST requests to register a new user in the system.
     *
     * This method accepts user details, checks if a username based on the
     * concatenation of last name and first name already exists, and if not,
     * creates a new user and saves it to the repository.
     *
     * @param firstName the first name of the user to be registered (required)
     * @param lastName the last name of the user to be registered (required)
     * @param password the password for the user account (required)
     * @param email the email address of the user to be registered (required)
     * @return a {@link ResponseEntity} containing:
     *
     * A success message and the ID of the newly registered user if registration is successful
     * A bad request message if the username is already in use
     *
     */

    @Operation(summary = "register a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "user registered successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comment.class))),
            @ApiResponse(responseCode = "404", description = "user registration unsuccessful", content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid input provided", content = @Content)
    })

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @RequestParam String firstName, @RequestParam String lastName,
            @RequestParam String password, @RequestParam String email)

    {
        Optional<ApplicationUser> search = Optional.ofNullable(userRepository.findByUsername(lastName + firstName));

        if(search.isPresent()){
            return ResponseEntity.badRequest().body("Username Is already in Use");
        }

//        String encryptedPassword = passwordEncoder.encode(password);

        ApplicationUser newUser = new ApplicationUser();

        newUser.setFirstName(firstName);
        newUser.setLastName(lastName);
        newUser.setUsername(lastName + firstName);
        newUser.setEmail(email);
        newUser.setPassword(password);
        newUser.setIfActive(true);

        ApplicationUser savedUser = userRepository.save(newUser);

        return ResponseEntity.ok("User registered successfully with ID: " + savedUser.getId());

    }

    @Operation(summary = "Update a user's details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApplicationUser.class))),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @PutMapping("edit/{id}")
    public ResponseEntity<ApplicationUser> updateUser(@PathVariable Long id, @RequestBody ApplicationUser updatedApplicationUserData) {
        Optional<ApplicationUser> existingUser = userRepository.findById(id);
        if (existingUser.isPresent()) {
            ApplicationUser applicationUser = existingUser.get();

            if (updatedApplicationUserData.getUsername() != null && !updatedApplicationUserData.getUsername().isEmpty()) {
                applicationUser.setUsername(updatedApplicationUserData.getUsername());
            }

            if (updatedApplicationUserData.getEmail() != null && !updatedApplicationUserData.getEmail().isEmpty()) {
                applicationUser.setEmail(updatedApplicationUserData.getEmail());
            }

            if (updatedApplicationUserData.getProfilePictureUrl() != null && !updatedApplicationUserData.getProfilePictureUrl().isEmpty()) {
                applicationUser.setProfilePictureUrl(updatedApplicationUserData.getProfilePictureUrl());
            }

            // Update description if provided
            if (updatedApplicationUserData.getDescription() != null) {
                applicationUser.setDescription(updatedApplicationUserData.getDescription());
            }

            ApplicationUser updatedApplicationUser = userRepository.save(applicationUser);
            return ResponseEntity.ok(updatedApplicationUser);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    /**
     * Handles HTTP DELETE requests to delete a user from the system.
     *
     * If both parameters are null, the method will return an error message indicating invalid parameters.
     *
     * @param userId the ID of the user to be deleted (optional)
     * @param username the username of the user to be deleted (optional)
     * @return a success message if the user is deleted successfully, or an error message if no valid parameters are provided
     */

    @Operation(summary = "Delete a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "user deleted successfully"),
            @ApiResponse(responseCode = "404", description = "user not found")
    })

    @DeleteMapping("/delete")
    public String deleteUser(@RequestParam(required = false) Long userId, @RequestParam(required = false) String username) {
        if (userId != null) {
            userRepository.deleteById(userId);
            return "User deleted successfully (id): " + userId;
        } else if (username != null) {
            userRepository.deleteByUsername(username);
            return "User deleted successfully (username): " + username;
        }
        return "Invalid parameters provided!";
    }
}