package coms309_roundtrip;

import coms309_roundtrip.BarcodeScanner.BarcodeRepository;
import coms309_roundtrip.groups.Group;
import coms309_roundtrip.personalGoal.PersonalGoal;
import coms309_roundtrip.socialMedia.comments.Comment;
import coms309_roundtrip.socialMedia.comments.CommentRepository;
import coms309_roundtrip.socialMedia.likes.Like;
import coms309_roundtrip.socialMedia.likes.LikeRepository;
import coms309_roundtrip.socialMedia.posts.Post;
import coms309_roundtrip.socialMedia.posts.PostRepository;
import coms309_roundtrip.user.*;
import coms309_roundtrip.FoodTable.*;
import coms309_roundtrip.groups.GroupRepository;
import coms309_roundtrip.personalGoal.PersonalGoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@SpringBootApplication
@EntityScan(basePackages = {

        "coms309_roundtrip.user",
        "coms309_roundtrip.groups",
        "coms309_roundtrip.FoodTable",
        "coms309_roundtrip.addFriend",
        "coms309_roundtrip.socialMedia.comments",
        "coms309_roundtrip.socialMedia.posts",
        "coms309_roundtrip.socialMedia.likes",
        "coms309_roundtrip.personalGoal",
        "coms309_roundtrip.chat",
        "coms309_roundtrip.Notifications",
        "coms309_roundtrip.BarcodeScanner",
        "coms309_roundtrip.LiquidTable",
        "coms309_roundtrip.WorkoutTracker.Workout",
        "coms309_roundtrip.WorkoutTracker.Cardio",
        "coms309_roundtrip.WorkoutTracker.Weightlifting"
})
public class BackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private PersonalGoalRepository personalGoalRepository;

    @Autowired
    private BarcodeRepository barcodeRepository;

    /**
@Bean
public CommandLineRunner dataLoader() {
    return args -> {
        // Fetch all existing users
        List<ApplicationUser> users = userRepository.findAll();

        // Check if sample users already exist before creating them
        if (users.stream().noneMatch(user -> "johndoe".equals(user.getUsername()))) {
            ApplicationUser user1 = new ApplicationUser();
            user1.setUsername("johndoe");
            user1.setEmail("johndoe@example.com");
            user1.setPassword("password123");
            user1.setIfActive(true);
            userRepository.save(user1);
            users.add(user1);  // Add to list to avoid re-fetching
        }

        if (users.stream().noneMatch(user -> "janedoe".equals(user.getUsername()))) {
            ApplicationUser user2 = new ApplicationUser();
            user2.setUsername("janedoe");
            user2.setEmail("janedoe@example.com");
            user2.setPassword("password456");
            user2.setIfActive(true);
            userRepository.save(user2);
            users.add(user2);
        }

        if (users.stream().noneMatch(user -> "alexsmith".equals(user.getUsername()))) {
            ApplicationUser user3 = new ApplicationUser();
            user3.setUsername("alexsmith");
            user3.setEmail("alexsmith@example.com");
            user3.setPassword("password789");
            user3.setIfActive(true);
            userRepository.save(user3);
            users.add(user3);
        }

        System.out.println("Sample user data loaded.");

        List<Group> groups = groupRepository.findAll();

        if (groups.stream().noneMatch(group -> "Project Team".equals(group.getGroupName()))) {
            Group group1 = new Group("Project Team");
            group1.setMembers(List.of(userRepository.findByUsername("johndoe"), userRepository.findByUsername("janedoe")));
            groupRepository.save(group1);
            groups.add(group1);
        }

        if (groups.stream().noneMatch(group -> "Hiking Buddies".equals(group.getGroupName()))) {
            Group group2 = new Group("Hiking Buddies");
            group2.setMembers(List.of(userRepository.findByUsername("janedoe"), userRepository.findByUsername("alexsmith")));
            groupRepository.save(group2);
            groups.add(group2);
        }

        System.out.println("Sample group data loaded.");

        List<Post> posts = postRepository.findAll();

        if (posts.stream().noneMatch(post -> "Excited to start a new project!".equals(post.getContent()))) {
            Post post1 = new Post();
            post1.setContent("Excited to start a new project!");
            post1.setUser(userRepository.findByUsername("johndoe"));
            post1.setImageUrl("https://gratisography.com/wp-content/uploads/2024/10/gratisography-cool-cat-800x525.jpg");
            postRepository.save(post1);
            posts.add(post1);
        }

        if (posts.stream().noneMatch(post -> "Yosemite trip was amazing!".equals(post.getContent()))) {
            Post post2 = new Post();
            post2.setContent("Yosemite trip was amazing!");
            post2.setUser(userRepository.findByUsername("janedoe"));
            post2.setImageUrl("https://gratisography.com/wp-content/uploads/2024/03/gratisography-funflower-800x525.jpg");
            postRepository.save(post2);
            posts.add(post2);
        }

        System.out.println("Sample posts loaded.");

        // Fetch all existing comments
        List<Comment> comments = commentRepository.findAll();

        if (comments.stream().noneMatch(comment -> "Good luck with your project!".equals(comment.getContent()))) {
            Comment comment1 = new Comment();
            comment1.setContent("Good luck with your project!");
            comment1.setUser(userRepository.findByUsername("janedoe"));
            comment1.setPost(postRepository.findByContent("Excited to start a new project!"));
            commentRepository.save(comment1);
            comments.add(comment1);
        }

        System.out.println("Sample comments loaded.");

        // Fetch all existing likes
        List<Like> likes = likeRepository.findAll();
        Post post1 = postRepository.findByContent("Excited to start a new project!");
        Post post2 = postRepository.findByContent("Yosemite trip was amazing!");
        ApplicationUser user1 = userRepository.findByUsername("johndoe");
        ApplicationUser user2 = userRepository.findByUsername("janedoe");

        if (likes.stream().noneMatch(like -> like.getPost().equals(post2) && like.getUser().equals(user1))) {
            Like like1 = new Like();
            like1.setUser(user1);
            like1.setPost(post2);
            likeRepository.save(like1);
            likes.add(like1);
        }

        if (likes.stream().noneMatch(like -> like.getPost().equals(post1) && like.getUser().equals(user2))) {
            Like like2 = new Like();
            like2.setUser(user2);
            like2.setPost(post1);
            likeRepository.save(like2);
            likes.add(like2);
        }

        System.out.println("Sample likes loaded.");

        // Fetch all existing personal goals
        List<PersonalGoal> personalGoals = personalGoalRepository.findAll();

        if (personalGoals.stream().noneMatch(goal -> goal.getUser().equals(user1))) {
            PersonalGoal goal1 = new PersonalGoal();
            goal1.setCalorieGoal(2000);
            goal1.setProteinGoal(150);
            goal1.setCarbGoal(250);
            goal1.setFatGoal(70);
            goal1.setUser(user1);
            personalGoalRepository.save(goal1);
            personalGoals.add(goal1);
        }

        if (personalGoals.stream().noneMatch(goal -> goal.getUser().equals(user2))) {
            PersonalGoal goal2 = new PersonalGoal();
            goal2.setCalorieGoal(1800);
            goal2.setProteinGoal(130);
            goal2.setCarbGoal(220);
            goal2.setFatGoal(60);
            goal2.setUser(user2);
            personalGoalRepository.save(goal2);
            personalGoals.add(goal2);
        }

        System.out.println("Sample personal goals loaded.");
    };
}
    **/

}
