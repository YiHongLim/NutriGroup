package roundtrip1.user;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


/**
 *
 * @author Mikhail McDade
 *
 */

@RestController
public class UserController
{
    //================================ for constructor-based Dependency Injection ===========================


    @Autowired
    private final UserRepository userRepository;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserController(UserRepository userRepository, PasswordEncoder  passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    //=============================== section for handling Register and Delete User =========================

    @GetMapping(path = "/users")
    List<User> getAllUsers(){ return userRepository.findAll(); }

    @GetMapping(path = "/users/{id}")
    Optional<User> getUserById( @PathVariable int id){
        return userRepository.findById(id);
    }

    @PostMapping(path = "/register")
    public ResponseEntity<String> registerUser(
            @RequestParam String lastName, @RequestParam String firstName,
            @RequestParam String emailId, @RequestParam String password)

    {
        User search = userRepository.findByEmailId(emailId);

        if(search != null){
            return ResponseEntity.badRequest().body("Email Is already in Use");
        }

        String encryptedPassword = passwordEncoder.encode(password);

        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmailId(emailId);
        user.setPassword(encryptedPassword);

        User savedUser = userRepository.save(user);

        return ResponseEntity.ok("User registered successfully with ID: " + savedUser.getId());

    }

    @DeleteMapping("/delete/{userId}")
    public String deleteUserID(@PathVariable long userId) {
        userRepository.deleteById(userId);
        return "User deleted successfully (id): " + userId;
    }

    @DeleteMapping("/userName/{userName}")
    public String deleteUserUN(@PathVariable String userName) {
        userRepository.deleteByUsername(userName);
        return "User deleted successfully (userName): " + userName;
    }

    @DeleteMapping("/userName/{eMail}")
    public String deleteUserEM(@PathVariable String eMail) {
        userRepository.deleteByEmailId(eMail);
        return "User deleted successfully (eMail): " + eMail;
    }

    //=======================================================================================================

}
