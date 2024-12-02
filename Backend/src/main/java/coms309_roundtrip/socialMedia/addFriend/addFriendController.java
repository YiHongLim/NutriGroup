package coms309_roundtrip.socialMedia.addFriend;

import coms309_roundtrip.user.ApplicationUser;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/friends")
public class addFriendController {

    private addFriendRepository addFriendRepository;

    @GetMapping()
    public List<ApplicationUser> getUsers() {
        return addFriendRepository.findAll();
    }

    @GetMapping("/{username}")
    public ApplicationUser getUser(@PathVariable String username) {
        return addFriendRepository.findByUsername(username);
    }

    @GetMapping("/{id}")
    public Optional<ApplicationUser> getUser(@PathVariable long id) {
        return addFriendRepository.findById(id);
    }

    @GetMapping("/add/{username}")
    public ApplicationUser getUserByUsername(@PathVariable String username) {
        return addFriendRepository.addByUsername(username);
    }

    @DeleteMapping("/remove/{username}")
    public String removeUser(@RequestParam(required = false) Long userId, @RequestParam(required = false) @PathVariable String username) {
        if (userId != null) {
            addFriendRepository.deleteById(userId);
            return "friend successfully removed (id): " + userId;
        } else if (username != null) {
            addFriendRepository.deleteByUsername(username);
            return "friend successfully removed (username): " + username;
        }
        return "Invalid parameters provided!";
    }

}