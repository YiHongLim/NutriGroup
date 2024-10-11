package coms309_roundtrip.ApplicationUsers.user;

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

    // List all users
    @GetMapping()
    public ResponseEntity<List<ApplicationUser>> listAllUsers() {
        List<ApplicationUser> applicationUsers = userRepository.findAll();
        return ResponseEntity.ok(applicationUsers);
    }

    @GetMapping(path = "/{id}")
    Optional<ApplicationUser> getUserById( @PathVariable Long id){
        return userRepository.findById(id);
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

    @PostMapping(path = "/register")
    public ResponseEntity<String> registerUser(
            @RequestParam ApplicationUser user)

    {
        Optional<ApplicationUser> search = userRepository.findByUsername(user.getLastName() + user.getFirstName());

        if(search.isPresent()){
            return ResponseEntity.badRequest().body("Email Is already in Use");
        }

        String encryptedPassword = passwordEncoder.encode(user.getPassword());

<<<<<<< HEAD
        ApplicationUser newUser = new ApplicationUser();

        newUser.setFirstName(user.getFirstName());
        newUser.setLastName(user.getLastName());
        newUser.setEmailId(user.getEmailId());
        newUser.setPassword(user.getPassword());
=======
        ApplicationUser user = new ApplicationUser();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setPassword(encryptedPassword);
>>>>>>> 5ca4901c3d6ad7a43f3c86337ee5f07d154d6034

        ApplicationUser savedUser = userRepository.save(user);

        return ResponseEntity.ok("User registered successfully with ID: " + savedUser.getId());

    }

    // Update user details
    @PutMapping("{id}/edit")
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

            // Update description if provided
            if (updatedApplicationUserData.getDescription() != null) {
                applicationUser.setDescription(updatedApplicationUserData.getDescription());
            }

            ApplicationUser updatedApplicationUser = userRepository.save(applicationUser);
            return ResponseEntity.ok(updatedApplicationUser);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{userId}")
    public String deleteUser(@PathVariable long userId) {
        userRepository.deleteById(userId);
        return "User deleted successfully (id): " + userId;
    }

    @DeleteMapping("/delete/{username}")
    public String deleteUser(@PathVariable String username) {
        userRepository.deleteByUsername(username);
        return "User deleted successfully (id): " + username;
    }
}