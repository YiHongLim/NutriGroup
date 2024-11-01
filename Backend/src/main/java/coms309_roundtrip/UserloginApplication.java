package coms309_roundtrip;

import coms309_roundtrip.user.*;
import coms309_roundtrip.FoodTable.*;
import coms309_roundtrip.groups.Group;
import coms309_roundtrip.groups.GroupRepository;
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
@EntityScan(basePackages = {"coms309_roundtrip.user", "coms309_roundtrip.groups", "coms309_roundtrip.FoodTable"})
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

//    @Bean
//    CommandLineRunner initDatabase(UserRepository userRepository) {
//        return args -> {
//            // Preload users
//            ApplicationUser hong = userRepository.findByUsername("hong")
//                    .orElseGet(() -> userRepository.save(new ApplicationUser("hong","hong123", "hong123@email.com")));
//
//            ApplicationUser janeSmith = userRepository.findByUsername("jane_smith")
//                    .orElseGet(() -> userRepository.save(new ApplicationUser("jane_smith", "securepass", "jane@example.com")));
//
//            ApplicationUser aliceJones = userRepository.findByUsername("alice_jones")
//                    .orElseGet(() -> userRepository.save(new ApplicationUser("alice_jones", "alicepwd", "alice@example.com")));
//
//            // Preload groups
//            if (groupRepository.findAll().isEmpty()) {
//                Group groupA = new Group("Group A");
//                groupA.setMembers(Arrays.asList(hong, janeSmith));  // Add hong and jane to Group A
//
//                Group groupB = new Group("Group B");
//                groupB.setMembers(Collections.singletonList(aliceJones));  // Add alice to Group B
//
//                Group groupC = new Group("Group C");
//                groupC.setMembers(Collections.emptyList());  // Empty group
//
//                // Save the groups
//                groupRepository.saveAll(Arrays.asList(groupA, groupB, groupC));
//
//                System.out.println("Groups have been preloaded into the database.");
//            }
//
//            if (foodRepository.findAll().isEmpty()) {
//                food pizza = new food(300, 12, 15, 36, 1, "Pizza");
//                food salad = new food(150, 5, 10, 8, 1, "Salad");
//
//                foodRepository.saveAll(Arrays.asList(pizza, salad));
//
//                System.out.println("Food items have been preloaded into the database.");
//            }
//
//        };
//    }
}
