package coms309_roundtrip.socialMedia.likes;

import coms309_roundtrip.socialMedia.posts.Post;
import coms309_roundtrip.socialMedia.posts.PostRepository;
import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/likes")
public class LikeController {

    private final LikeRepository likeRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    @Autowired
    public LikeController(LikeRepository likeRepository, PostRepository postRepository, UserRepository userRepository) {
        this.likeRepository = likeRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    // New GET endpoint to get likes by post ID
    @GetMapping("/post/{postId}")
    public ResponseEntity<List<Like>> getLikesByPostId(@PathVariable Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
        List<Like> likes = likeRepository.findByPost(post);
        return new ResponseEntity<>(likes, HttpStatus.OK);
    }

    // New GET endpoint to get likes by user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Like>> getLikesByUserId(@PathVariable Long userId) {
        ApplicationUser user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        List<Like> likes = likeRepository.findByUser(user);
        return new ResponseEntity<>(likes, HttpStatus.OK);
    }

    @PostMapping("/add/{postId}/{userId}")
    @Transactional
    public ResponseEntity<String> addLike(@PathVariable Long  postId, @PathVariable Long userId) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
        if (likeRepository.existsByPostIdAndUserId(postId, userId)) {
            return new ResponseEntity<>("User already liked this post", HttpStatus.BAD_REQUEST);
        }
        ApplicationUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Like like = new Like(user, post);
        likeRepository.save(like);
        post.setLikeCount(post.getLikeCount() + 1);
        postRepository.save(post);
        return ResponseEntity.ok("Like added");
    }


    @DeleteMapping("/remove/{postId}/{userId}")
    @Transactional
    public ResponseEntity<String> removeLikeFromPost(@PathVariable Long postId, @PathVariable Long userId) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
        Like like = likeRepository.findByPostIdAndUserId(postId, userId).orElseThrow(() -> new RuntimeException("Like not found"));
        likeRepository.delete(like);

        if (post.getLikeCount() > 0) {
            post.setLikeCount(post.getLikeCount() - 1);
        }
        postRepository.save(post);
        return new ResponseEntity<>("Like removed successfully", HttpStatus.OK);
    }
}
