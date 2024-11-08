package coms309_roundtrip;

import coms309_roundtrip.socialMedia.comments.Comment;
import coms309_roundtrip.socialMedia.comments.CommentRepository;
import coms309_roundtrip.socialMedia.likes.Like;
import coms309_roundtrip.socialMedia.likes.LikeRepository;
import coms309_roundtrip.socialMedia.posts.Post;
import coms309_roundtrip.socialMedia.posts.PostRepository;
import coms309_roundtrip.user.*;
import coms309_roundtrip.FoodTable.*;
import coms309_roundtrip.groups.Group;
import coms309_roundtrip.groups.GroupRepository;
import coms309_roundtrip.personalGoal.PersonalGoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.Collections;

@SpringBootApplication
@EntityScan(basePackages = {
        "coms309_roundtrip.user",
        "coms309_roundtrip.groups",
        "coms309_roundtrip.FoodTable",
        "coms309_roundtrip.socialMedia.comments",
        "coms309_roundtrip.socialMedia.posts",
        "coms309_roundtrip.socialMedia.likes",
        "coms309_roundtrip.personalGoal",
        "coms309_roundtrip.chat",
        "coms309_roundtrip.Notifications"
})
public class UserloginApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserloginApplication.class, args);
    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private foodRepository foodRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private PersonalGoalRepository personalGoalRepository;

//    @Bean
//    public CommandLineRunner dataLoader() {
//        return args -> {
//            // Create sample users
//            ApplicationUser user1 = new ApplicationUser();
//            user1.setUsername("johndoe");
//            user1.setEmail("johndoe@example.com");
//            user1.setPassword(passwordEncoder.encode("password123"));
//            user1.setIfActive(true);
//            userRepository.save(user1);
//
//            ApplicationUser user2 = new ApplicationUser();
//            user2.setUsername("janedoe");
//            user2.setEmail("janedoe@example.com");
//            user2.setPassword(passwordEncoder.encode("password456"));
//            user1.setIfActive(true);
//            userRepository.save(user2);
//
//            // Create sample posts
//            Post post1 = new Post();
//            post1.setContent("Excited to start a new project!");
//            post1.setUser(user1);
//            postRepository.save(post1);
//
//            Post post2 = new Post();
//            post2.setContent("Yosemite trip was amazing!");
//            post2.setUser(user2);
//            postRepository.save(post2);
//
//            // Create sample comments
//            Comment comment1 = new Comment();
//            comment1.setContent("Good luck with your project!");
//            comment1.setUser(user2);
//            comment1.setPost(post1);
//            commentRepository.save(comment1);
//
//            Comment comment2 = new Comment();
//            comment2.setContent("Nature is incredible, thanks for sharing!");
//            comment2.setUser(user1);
//            comment2.setPost(post2);
//            commentRepository.save(comment2);
//
//            // Create sample likes
//            Like like1 = new Like();
//            like1.setUser(user1);
//            like1.setPost(post2);
//            likeRepository.save(like1);
//
//            Like like2 = new Like();
//            like2.setUser(user2);
//            like2.setPost(post1);
//            likeRepository.save(like2);
//
//            System.out.println("Sample social media data loaded.");
//        };
//    }

}
