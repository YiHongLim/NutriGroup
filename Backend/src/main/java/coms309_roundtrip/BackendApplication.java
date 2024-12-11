package coms309_roundtrip;

import coms309_roundtrip.BarcodeScanner.BarcodeRepository;
import coms309_roundtrip.WorkoutTracker.Cardio.Cardio;
import coms309_roundtrip.WorkoutTracker.Cardio.CardioRepository;
import coms309_roundtrip.WorkoutTracker.Weightlifting.Weightlifting;
import coms309_roundtrip.WorkoutTracker.Weightlifting.WeightliftingRepository;
import coms309_roundtrip.WorkoutTracker.Workout.Workout;
import coms309_roundtrip.WorkoutTracker.Workout.WorkoutRepository;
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
        "coms309_roundtrip.socialMedia.addFriend",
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

    @Autowired
    private WorkoutRepository workoutRepository;

    @Autowired
    private CardioRepository cardioRepository;

    @Autowired
    private WeightliftingRepository weightliftingRepository;

///**
@Bean
public CommandLineRunner dataLoader() {
    return args -> {
        // Fetch all existing users
        List<ApplicationUser> users = userRepository.findAll();

        // Check if sample users already exist before creating them
        ApplicationUser user1 = createUserIfNotExists("johndoe", "johndoe@example.com", "password123");
        ApplicationUser user2 = createUserIfNotExists("janedoe", "janedoe@example.com", "password456");
        ApplicationUser user3 = createUserIfNotExists("alexsmith", "alexsmith@example.com", "password789");

        System.out.println("Sample user data loaded.");

        // Add multiple workouts for user1
        createWorkoutWithActivities(user1, "Morning Cardio", "2024-12-07", 500,
                "Running", 30, 7,
                "Bench Press", 4, 12, 80);
        createWorkoutWithActivities(user1, "Afternoon Strength", "2024-12-08", 600,
                "Cycling", 45, 6,
                "Deadlift", 3, 10, 100);

        // Add workouts for user2
        createWorkoutWithActivities(user2, "Evening Routine", "2024-12-07", 400,
                "Swimming", 25, 5,
                "Squat", 4, 8, 120);

        createWorkoutWithActivities(user2, "Weekend Hike", "2024-12-09", 350,
                "Hiking", 60, 5,
                "Pull-ups", 3, 15, 0);

        // Add workouts for user3
        createWorkoutWithActivities(user3, "Strength and Cardio", "2024-12-10", 550,
                "Rowing", 40, 6,
                "Overhead Press", 4, 10, 60);

        System.out.println("Sample data for workouts, cardio, and weightlifting loaded.");

        // Load other entities like groups, posts, comments, likes, and personal goals
        loadGroups();
        loadPostsAndComments();
        loadLikes();
        loadPersonalGoals(user1, user2, user3);

        System.out.println("All sample data loaded successfully.");
    };
}

    private void loadGroups() {
        List<Group> groups = groupRepository.findAll();

        if (groups.stream().noneMatch(group -> "Project Team".equals(group.getGroupName()))) {
            Group group1 = new Group("Project Team");
            group1.setMembers(List.of(userRepository.findByUsername("johndoe"), userRepository.findByUsername("janedoe")));
            groupRepository.save(group1);
        }

        if (groups.stream().noneMatch(group -> "Hiking Buddies".equals(group.getGroupName()))) {
            Group group2 = new Group("Hiking Buddies");
            group2.setMembers(List.of(userRepository.findByUsername("janedoe"), userRepository.findByUsername("alexsmith")));
            groupRepository.save(group2);
        }

        System.out.println("Sample group data loaded.");
    }

    private void loadPostsAndComments() {
        List<Post> posts = postRepository.findAll();

        if (posts.stream().noneMatch(post -> "Excited to start a new project!".equals(post.getContent()))) {
            Post post1 = new Post();
            post1.setContent("Excited to start a new project!");
            post1.setUser(userRepository.findByUsername("johndoe"));
            post1.setImageUrl("https://gratisography.com/wp-content/uploads/2024/10/gratisography-cool-cat-800x525.jpg");
            postRepository.save(post1);
        }

        if (posts.stream().noneMatch(post -> "Yosemite trip was amazing!".equals(post.getContent()))) {
            Post post2 = new Post();
            post2.setContent("Yosemite trip was amazing!");
            post2.setUser(userRepository.findByUsername("janedoe"));
            post2.setImageUrl("https://gratisography.com/wp-content/uploads/2024/03/gratisography-funflower-800x525.jpg");
            postRepository.save(post2);
        }

        System.out.println("Sample posts loaded.");

        List<Comment> comments = commentRepository.findAll();

        if (comments.stream().noneMatch(comment -> "Good luck with your project!".equals(comment.getContent()))) {
            Comment comment1 = new Comment();
            comment1.setContent("Good luck with your project!");
            comment1.setUser(userRepository.findByUsername("janedoe"));
            comment1.setPost(postRepository.findByContent("Excited to start a new project!"));
            commentRepository.save(comment1);
        }

        System.out.println("Sample comments loaded.");
    }

    private void loadLikes() {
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
        }

        if (likes.stream().noneMatch(like -> like.getPost().equals(post1) && like.getUser().equals(user2))) {
            Like like2 = new Like();
            like2.setUser(user2);
            like2.setPost(post1);
            likeRepository.save(like2);
        }

        System.out.println("Sample likes loaded.");
    }

    private void loadPersonalGoals(ApplicationUser user1, ApplicationUser user2, ApplicationUser user3) {
        List<PersonalGoal> personalGoals = personalGoalRepository.findAll();

        if (personalGoals.stream().noneMatch(goal -> goal.getUser().equals(user1))) {
            PersonalGoal goal1 = new PersonalGoal();
            goal1.setCalorieGoal(2000);
            goal1.setProteinGoal(150);
            goal1.setCarbGoal(250);
            goal1.setFatGoal(70);
            goal1.setUser(user1);
            personalGoalRepository.save(goal1);
        }

        if (personalGoals.stream().noneMatch(goal -> goal.getUser().equals(user2))) {
            PersonalGoal goal2 = new PersonalGoal();
            goal2.setCalorieGoal(1800);
            goal2.setProteinGoal(130);
            goal2.setCarbGoal(220);
            goal2.setFatGoal(60);
            goal2.setUser(user2);
            personalGoalRepository.save(goal2);
        }

        if (personalGoals.stream().noneMatch(goal -> goal.getUser().equals(user3))) {
            PersonalGoal goal3 = new PersonalGoal();
            goal3.setCalorieGoal(2100);
            goal3.setProteinGoal(140);
            goal3.setCarbGoal(230);
            goal3.setFatGoal(75);
            goal3.setUser(user3);
            personalGoalRepository.save(goal3);
        }

        System.out.println("Sample personal goals loaded.");
    }
// **/

    private ApplicationUser createUserIfNotExists(String username, String email, String password) {
        // Check if the user already exists in the database
        ApplicationUser user = userRepository.findByUsername(username);
        if (user == null) {
            // Create a new user if not found
            user = new ApplicationUser();
            user.setUsername(username);
            user.setEmail(email);
            user.setPassword(passwordEncoder.encode(password)); // Encoding the password
            user.setIfActive(true);
            userRepository.save(user);
            System.out.println("User created: " + username);
        }
        return user; // Return the existing or newly created user
    }

    private void createWorkoutWithActivities(ApplicationUser user, String workoutName, String date, int caloriesBurnt,
                                         String cardioName, int duration, int intensity,
                                         String weightliftingName, int sets, int reps, int weight) {
        // Check if workout already exists
        if (workoutRepository.findByNameAndUserId(workoutName, user.getId()).isEmpty()) {
            // Create workout
            Workout workout = new Workout(workoutName, user.getId(), date, caloriesBurnt);
            workoutRepository.save(workout);

            // Create cardio activity
            Cardio cardio = new Cardio(cardioName, duration, intensity, user.getId());
            cardioRepository.save(cardio);

            // Create weightlifting activity
            Weightlifting weightlifting = new Weightlifting(weightliftingName, sets, reps, weight, user.getId());
            weightliftingRepository.save(weightlifting);

            System.out.println("Workout created: " + workoutName + " for user: " + user.getUsername());
        }
    }

}
