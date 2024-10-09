package roundtrip1.user;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.codec.ByteArrayEncoder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import roundtrip1.SecurityConfig;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController
{

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    private UserController userController;

    @GetMapping(path = "/users")
    List<User> getAllUsers(){ return userRepository.findAll(); }

    @GetMapping(path = "/register")
    public static ResponseEntity<String> registerUser(
            @RequestParam String lastName, @RequestParam String firstName,
            @RequestParam String emailId, @RequestParam String password){

        String encryptedPassword = passwordEncoder.encode(password);

        // Create new user object
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmailId(emailId);
        user.setPassword(encryptedPassword);

        // Save the user to the database
        return userRepository.save(user);

    }

    public static void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }

    // Register endpoint
    @PostMapping("/register")
    public String register(@RequestParam String lastName, @RequestParam String firstName,
                           @RequestParam String emailId, @RequestParam String password) {
        ResponseEntity<String> user = UserController.registerUser(lastName, firstName, emailId, password);
        return "User registered with ID: " + user.getBody();
    }

    // Delete user by ID endpoint
    @DeleteMapping("/{id}")
    public String deletedUser(@PathVariable Long id) {
        UserController.deleteUser(id);
        return "User with ID " + id + " deleted.";
    }

}
