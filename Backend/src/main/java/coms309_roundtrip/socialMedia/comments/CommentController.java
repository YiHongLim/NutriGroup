package coms309_roundtrip.socialMedia.comments;

import coms309_roundtrip.socialMedia.posts.Post;
import coms309_roundtrip.socialMedia.posts.PostRepository;
import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.service.annotation.GetExchange;

import java.util.List;

@RestController
@RestControllerAdvice
@RequestMapping("/comments")
public class CommentController {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    @Autowired
    public CommentController(CommentRepository commentRepository, PostRepository postRepository, UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Operation(summary = "Get a comment by postId")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the comment",
            content = { @Content(mediaType = "application/json",
            schema = @Schema(implementation = Comment.class)) }),
            @ApiResponse(responseCode = "404", description = "Comment not found",
            content = @Content)
    })
    @GetMapping("/post/{postId}")
    public ResponseEntity<List<Comment>> getCommentsByPostId(@PathVariable Long postId,
                                                             @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Get comments by postID", required = true, content = @Content(mediaType = "application/json",
                                                             schema = @Schema(implementation = Comment.class), examples = @ExampleObject(value = "{ \"content\": \"Great post\", \"userId\": 1"))) @RequestBody Comment comment){
        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
        List<Comment> comments = commentRepository.findByPost(post);
        return new ResponseEntity<>(comments, HttpStatus.OK);
    }

    @Operation(summary = "Get comments by userId")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comments retrieved successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comment.class))),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Comment>> getCommentsByUserId(@PathVariable Long userId) {
        ApplicationUser user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        List<Comment> comments = commentRepository.findByUser(user);
        return new ResponseEntity<>(comments, HttpStatus.OK);
    }

    @Operation(summary = "Add a comment to a post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Comment added successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comment.class))),
            @ApiResponse(responseCode = "404", description = "Post or User not found", content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid input provided", content = @Content)
    })
    @PostMapping("/add/{postId}/{userId}")
    public ResponseEntity<String> addComment(@PathVariable Long postId, @PathVariable Long userId, @RequestBody Comment commentDetails) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
        ApplicationUser user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = new Comment();
        comment.setContent(commentDetails.getContent());
        comment.setUser(user);
        comment.setPost(post);
        commentRepository.save(comment);

        post.setCommentCount(post.getCommentCount() + 1);
        postRepository.save(post);
        return new ResponseEntity<>("Comment: \"" + comment.getContent() + "\" added", HttpStatus.CREATED);
    }

    @Operation(summary = "Update a comment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comment updated successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comment.class))),
            @ApiResponse(responseCode = "404", description = "Comment not found", content = @Content)
    })
    @PutMapping("update/{commentId}")
    public ResponseEntity<Comment> updateComment(@PathVariable Long commentId, @RequestBody Comment commentDetails) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(() -> new RuntimeException("Comment not found"));
        comment.setContent(commentDetails.getContent());
        commentRepository.save(comment);
        return new ResponseEntity<>(comment, HttpStatus.OK);
    }

    @Operation(summary = "Delete a comment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comment deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Comment not found")
    })
    @DeleteMapping("/delete/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable Long commentId) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(() -> new RuntimeException("Comment not found"));
        Post post = comment.getPost();
        commentRepository.delete(comment);

        post.setCommentCount(post.getCommentCount() - 1);
        postRepository.save(post);
        return new ResponseEntity<>("Comment deleted", HttpStatus.OK);
    }
}
