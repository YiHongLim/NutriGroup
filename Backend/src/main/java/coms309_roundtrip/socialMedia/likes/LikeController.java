package coms309_roundtrip.socialMedia.likes;

import coms309_roundtrip.socialMedia.posts.Post;
import coms309_roundtrip.socialMedia.posts.PostRepository;
import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(summary = "Get all likes by post ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Likes retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Like.class))),
            @ApiResponse(responseCode = "404", description = "Post not found", content = @Content)
    })    @GetMapping("/post/{postId}")
    public ResponseEntity<List<Like>> getLikesByPostId(@PathVariable Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
        List<Like> likes = likeRepository.findByPost(post);
        return new ResponseEntity<>(likes, HttpStatus.OK);
    }

    @Operation(summary = "Get all likes by user ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Likes retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Like.class))),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Like>> getLikesByUserId(@PathVariable Long userId) {
        ApplicationUser user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        List<Like> likes = likeRepository.findByUser(user);
        return new ResponseEntity<>(likes, HttpStatus.OK);
    }

    @Operation(summary = "Add a like to a post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Like added successfully"),
            @ApiResponse(responseCode = "400", description = "User already liked this post", content = @Content),
            @ApiResponse(responseCode = "404", description = "Post or user not found", content = @Content)
    })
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

    @Operation(summary = "Remove a like from a post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Like removed successfully"),
            @ApiResponse(responseCode = "404", description = "Post or like not found", content = @Content)
    })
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
