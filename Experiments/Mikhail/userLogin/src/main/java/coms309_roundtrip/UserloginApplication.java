package coms309_roundtrip;

import coms309_roundtrip.ApplicationUsers.user.ApplicationUser;
import coms309_roundtrip.ApplicationUsers.user.UserRepository;
import coms309_roundtrip.ApplicationUsers.groups.Group;
import coms309_roundtrip.ApplicationUsers.groups.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import coms309_roundtrip.ApplicationUsers.FoodTable.foodRepository;
import coms309_roundtrip.ApplicationUsers.FoodTable.food;

import java.util.Arrays;
import java.util.Collections;

@SpringBootApplication
<<<<<<< HEAD
@EntityScan(basePackages = {"coms309_roundtrip.ApplicationUsers.**"})
=======
@EntityScan(basePackages = {"coms309_roundtrip.ApplicationUsers.FoodTable", "coms309_roundtrip.ApplicationUsers.user", "coms309_roundtrip.ApplicationUsers.groups"})
>>>>>>> 2c604190868476a69ab08d824f2ca869a12f93a4
public class UserloginApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserloginApplication.class, args);
    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private foodRepository foodRepository;

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            // Preload users
            ApplicationUser hong = userRepository.findByUsername("hong")
                    .orElseGet(() -> userRepository.save(new ApplicationUser("hong", passwordEncoder.encode("hong123"), "hong@email.com", "Yi Hong", "Lim", true)));

            ApplicationUser janeSmith = userRepository.findByUsername("jane_smith")
                    .orElseGet(() -> userRepository.save(new ApplicationUser("jane_smith", passwordEncoder.encode("securepass"), "jane@example.com", "Jane", "Smith",true)));

            ApplicationUser aliceJones = userRepository.findByUsername("alice_jones")
                    .orElseGet(() -> userRepository.save(new ApplicationUser("alice_jones", passwordEncoder.encode("alicepwd"), "alice@example.com","Alice", "Jones", true)));

            // Preload groups
            if (groupRepository.findAll().isEmpty()) {
                Group groupA = new Group("Group A");
                groupA.setMembers(Arrays.asList(hong, janeSmith));  // Add hong and jane to Group A

                Group groupB = new Group("Group B");
                groupB.setMembers(Collections.singletonList(aliceJones));  // Add alice to Group B

                Group groupC = new Group("Group C");
                groupC.setMembers(Collections.emptyList());  // Empty group

                // Save the groups
                groupRepository.saveAll(Arrays.asList(groupA, groupB, groupC));

                System.out.println("Groups have been preloaded into the database.");

                ApplicationUser user1 = new ApplicationUser("John", "doe", "john@somemail.com", "DontLookAtMyPassword", true);
                ApplicationUser user2 = new ApplicationUser("Jane", "Johnson", "jane@somemail.com", "password", true);
                ApplicationUser user3 = new ApplicationUser("Justin", "Juli", "justin@somemail.com", "juli2Cool", true);
                userRepository.save(user1);
                userRepository.save(user2);
                userRepository.save(user3);

                if (foodRepository.findAll().isEmpty()) {
                    food pizza = new food(300, 12, 15, 36, 1, "Pizza");
                    food salad = new food(150, 5, 10, 8, 1, "Salad");

                    foodRepository.saveAll(Arrays.asList(pizza, salad));

                    System.out.println("Food items have been preloaded into the database.");
                }
            }
        };
    }
}
