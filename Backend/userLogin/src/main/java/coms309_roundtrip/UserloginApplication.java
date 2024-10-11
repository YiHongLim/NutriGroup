package coms309_roundtrip;

import coms309_roundtrip.ApplicationUsers.user.ApplicationUser;
import coms309_roundtrip.ApplicationUsers.user.UserRepository;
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
@EntityScan(basePackages = {"coms309_roundtrip.ApplicationUsers.user", "coms309_roundtrip.groups"})
public class UserloginApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserloginApplication.class, args);
    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private GroupRepository groupRepository;
    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            // Preload users
            ApplicationUser hong = userRepository.findByUsername("hong")
                    .orElseGet(() -> userRepository.save(new ApplicationUser("hong", passwordEncoder.encode("hong123"), "hong@email.com")));

            ApplicationUser janeSmith = userRepository.findByUsername("jane_smith")
                    .orElseGet(() -> userRepository.save(new ApplicationUser("jane_smith", passwordEncoder.encode("securepass"), "jane@example.com")));

            ApplicationUser aliceJones = userRepository.findByUsername("alice_jones")
                    .orElseGet(() -> userRepository.save(new ApplicationUser("alice_jones", passwordEncoder.encode("alicepwd"), "alice@example.com")));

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
            }
        };
    }
}
