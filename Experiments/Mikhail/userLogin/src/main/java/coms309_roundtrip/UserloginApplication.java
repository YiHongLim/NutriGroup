package coms309_roundtrip;

import coms309_roundtrip.ApplicationUsers.user.ApplicationUser;
import coms309_roundtrip.ApplicationUsers.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.support.TransactionTemplate;

@SpringBootApplication
@EntityScan(basePackages = {"coms309_roundtrip.ApplicationUsers.user", "coms309_roundtrip.UserGroups"})
public class UserloginApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserloginApplication.class, args);
    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, TransactionTemplate transactionTemplate) {
        return args -> {
            // Check if 'hong' already exists before inserting
            if (userRepository.findByUsername("hong").isEmpty()) {
                ApplicationUser applicationUser1 = new ApplicationUser("hong", passwordEncoder.encode("hong123"), "hong@email.com", true);
                userRepository.save(applicationUser1);
            }

            // Check if 'jane_smith' already exists before inserting
            if (userRepository.findByUsername("jane_smith").isEmpty()) {
                ApplicationUser applicationUser2 = new ApplicationUser("jane_smith", passwordEncoder.encode("securepass"), "jane@example.com", true);
                userRepository.save(applicationUser2);
            }

            // Check if 'alice_jones' already exists before inserting
            if (userRepository.findByUsername("alice_jones").isEmpty()) {
                ApplicationUser applicationUser3 = new ApplicationUser("alice_jones", passwordEncoder.encode("alicepwd"), "alice@example.com", true);
                userRepository.save(applicationUser3);
            }

            System.out.println("Users have been preloaded into the database.");

            ApplicationUser user1 = new ApplicationUser("John", "doe", "john@somemail.com", "DontLookAtMyPassword", true);
            ApplicationUser user2 = new ApplicationUser("Jane", "Johnson", "jane@somemail.com", "password", true);
            ApplicationUser user3 = new ApplicationUser("Justin", "Juli", "justin@somemail.com", "juli2Cool", true);
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

        };
    }
}
