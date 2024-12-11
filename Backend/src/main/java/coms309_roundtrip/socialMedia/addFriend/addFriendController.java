package coms309_roundtrip.socialMedia.addFriend;

import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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

    @GetMapping()
    public ResponseEntity<?> getAllFriendships() {
        List<addFriend> friendships = addFriendRepository.findAll();

        if (friendships.isEmpty()) {
            return ResponseEntity.ok("No friendships found.");
        }

        return ResponseEntity.ok(friendships);
    }

    @PostMapping("/add/{username}/{currentUsername}")
    public ResponseEntity<String> addFriend(@PathVariable String username, @PathVariable String currentUsername) {

        if (currentUsername.equals(username)) {
            return ResponseEntity.badRequest().body("You cannot add yourself as a friend.");
        }

        Optional<ApplicationUser> currentUserOpt = Optional.ofNullable(userRepository.findByUsername(currentUsername));
        Optional<ApplicationUser> friendUserOpt = Optional.ofNullable(userRepository.findByUsername(username));

        if (currentUserOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Current user not found: " + currentUsername);
        }

        if (friendUserOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Friend user not found: " + username);
        }

        ApplicationUser currentUser = currentUserOpt.get();
        ApplicationUser friendUser = friendUserOpt.get();

        // Check if users are already friends
        if (addFriendRepository.existsByUsers(currentUser, friendUser)) {
            return ResponseEntity.badRequest().body("You are already friends with " + username);
        }

        // Save the friendship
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
    @Transactional
    @DeleteMapping("/remove/{username}/{currentUsername}")
    public ResponseEntity<String> removeFriend(@PathVariable String username, @PathVariable String currentUsername) {
        Optional<ApplicationUser> currentUserOpt = Optional.ofNullable(userRepository.findByUsername(currentUsername));
        Optional<ApplicationUser> friendUserOpt = Optional.ofNullable(userRepository.findByUsername(username));

        if (currentUsername.equals(username)) {
            return ResponseEntity.badRequest().body("You cannot remove yourself as a friend.");
        }

        if (currentUserOpt.isEmpty() || friendUserOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("User or friend not found!");
        }

        ApplicationUser currentUser = currentUserOpt.get();
        ApplicationUser friendUser = friendUserOpt.get();

        addFriendRepository.deleteByUsers(currentUser, friendUser);
        return ResponseEntity.ok("Friend successfully removed: " + username);
    }
}
