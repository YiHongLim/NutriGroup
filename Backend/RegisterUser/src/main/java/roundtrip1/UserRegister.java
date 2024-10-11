package roundtrip1;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import roundtrip1.user.User;
import roundtrip1.user.UserRepository;


@SpringBootApplication
@EnableJpaRepositories
public class UserRegister {
    public static void main(String[] args) { SpringApplication.run(UserRegister.class, args); }

    @Bean
    CommandLineRunner initUser(UserRepository userRepository) {
        return args -> {
            User user1 = new User("John", "doe", "john@somemail.com", "DontLookAtMyPassword", true);
            User user2 = new User("Jane", "Johnson", "jane@somemail.com", "password", true);
            User user3 = new User("Justin", "Juli", "justin@somemail.com", "juli2Cool", true);
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

        };
    }
}
