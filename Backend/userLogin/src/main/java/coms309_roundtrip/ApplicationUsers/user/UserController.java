package coms309_roundtrip.ApplicationUsers.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // List all users
    @GetMapping("/users")
    public ResponseEntity<List<ApplicationUser>> listAllUsers() {
        List<ApplicationUser> applicationUsers = userRepository.findAll();
        return ResponseEntity.ok(applicationUsers);
    }

    // TODO: Get user by ID
    @GetMapping("/users/{id}")
    public ResponseEntity<ApplicationUser> getUserById(@PathVariable Long id) {
        Optional<ApplicationUser> user = userRepository.findById(id);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // Log in a user
    @GetMapping("/login")
    public ResponseEntity<ApplicationUser> loginUser(@RequestParam String username, @RequestParam String password) {
        Optional<ApplicationUser> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            // Check if the password matches
            if (password.equals(user.get().getPassword())) {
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

    // Update user details
    @PutMapping("/{id}/edit")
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


            ApplicationUser updatedApplicationUser = userRepository.save(applicationUser);
            return ResponseEntity.ok(updatedApplicationUser);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}