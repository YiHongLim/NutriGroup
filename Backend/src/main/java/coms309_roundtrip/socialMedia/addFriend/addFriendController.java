package coms309_roundtrip.socialMedia.addFriend;

import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/friends")
public class addFriendController {

    private final UserRepository userRepository;
    private final addFriendRepository addFriendRepository;

    @Autowired
    public addFriendController(UserRepository userRepository, addFriendRepository addFriendRepository) {
        this.userRepository = userRepository;
        this.addFriendRepository = addFriendRepository;
    }

    @PostMapping("/add/{username}")
    public ResponseEntity<String> addFriend(@PathVariable String username, @RequestParam String currentUsername) {
        Optional<ApplicationUser> currentUserOpt = Optional.ofNullable(userRepository.findByUsername(currentUsername));
        Optional<ApplicationUser> friendUserOpt = Optional.ofNullable(userRepository.findByUsername(username));

        if (currentUserOpt.isEmpty() || friendUserOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("User or friend not found!");
        }

        ApplicationUser currentUser = currentUserOpt.get();
        ApplicationUser friendUser = friendUserOpt.get();

        if (addFriendRepository.existsByUsers(currentUser, friendUser)) {
            return ResponseEntity.badRequest().body("You are already friends with " + username);
        }

        addFriend friendship = new addFriend(currentUser, friendUser);
        addFriendRepository.save(friendship);

        return ResponseEntity.ok("Friend added successfully: " + username);
    }

    // Get friends of a user
    @GetMapping("/{username}")
    public ResponseEntity<?> getFriends(@PathVariable String username) {
        Optional<ApplicationUser> userOpt = Optional.ofNullable(userRepository.findByUsername(username));
        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("User not found!");
        }

        ApplicationUser user = userOpt.get();
        return ResponseEntity.ok(addFriendRepository.findFriendsByUser(user));
    }

    // Remove a friend
    @DeleteMapping("/remove")
    public ResponseEntity<String> removeFriend(@RequestParam String username, @RequestParam String currentUsername) {
        Optional<ApplicationUser> currentUserOpt = Optional.ofNullable(userRepository.findByUsername(currentUsername));
        Optional<ApplicationUser> friendUserOpt = Optional.ofNullable(userRepository.findByUsername(username));

        if (currentUserOpt.isEmpty() || friendUserOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("User or friend not found!");
        }

        ApplicationUser currentUser = currentUserOpt.get();
        ApplicationUser friendUser = friendUserOpt.get();

        addFriendRepository.deleteByUsers(currentUser, friendUser);
        return ResponseEntity.ok("Friend successfully removed: " + username);
    }
}
