package coms309_roundtrip.userlogin;

import coms309_roundtrip.userlogin.user.User;
import coms309_roundtrip.userlogin.user.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UserloginApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserloginApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            // Check if 'hong' already exists before inserting
            if (userRepository.findByUsername("hong").isEmpty()) {
                User user1 = new User("hong", "hong123", "hong@email.com");
                userRepository.save(user1);
            }

            // Check if 'jane_smith' already exists before inserting
            if (userRepository.findByUsername("jane_smith").isEmpty()) {
                User user2 = new User("jane_smith", "securepass", "jane@example.com");
                userRepository.save(user2);
            }

            // Check if 'alice_jones' already exists before inserting
            if (userRepository.findByUsername("alice_jones").isEmpty()) {
                User user3 = new User("alice_jones", "alicepwd", "alice@example.com");
                userRepository.save(user3);
            }

            System.out.println("Users have been preloaded into the database.");
        };
    }
}
