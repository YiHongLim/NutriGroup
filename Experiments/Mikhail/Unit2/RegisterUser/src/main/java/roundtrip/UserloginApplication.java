package roundtrip;

import roundtrip.Users.ApplicationUser;
import roundtrip.Users.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import roundtrip.FoodTable.foodRepository;
import roundtrip.FoodTable.food;

import java.util.Arrays;
import java.util.Collections;

@SpringBootApplication
@EntityScan(basePackages = {"roundtrip.**"})
public class UserloginApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserloginApplication.class, args);
    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private foodRepository foodRepository;

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {

                ApplicationUser user1 = new ApplicationUser("mike", "larry", "mike@somemail.com", "DontLookAtMyPasswordAgain", true);
                ApplicationUser user2 = new ApplicationUser("Jane", "Johnson", "jane@somemail.com", "password", true);
                ApplicationUser user3 = new ApplicationUser("Justin", "Juli", "justin@somemail.com", "juli2Cool", true);

                if (userRepository.findByUsername(user1.getUsername()).isEmpty()) {
                    userRepository.save(user1);
                }
                if (userRepository.findByUsername(user2.getUsername()).isEmpty()) {
                    userRepository.save(user2);
                }
                if (userRepository.findByUsername(user3.getUsername()).isEmpty()) {
                    userRepository.save(user3);
                }

                if (foodRepository.findAll().isEmpty()) {
                    food pizza = new food(300, 12, 15, 36, 1, "Pizza");
                    food salad = new food(150, 5, 10, 8, 1, "Salad");

                    foodRepository.saveAll(Arrays.asList(pizza, salad));

                    System.out.println("Food items have been preloaded into the database.");
                }
        };
    }
}
