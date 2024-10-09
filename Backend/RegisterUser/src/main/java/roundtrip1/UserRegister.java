package roundtrip1;

import org.springframework.*;

import roundtrip1.user.User;
import roundtrip1.user.UserRepository;

public class UserRegister {
    public static void main(String[] args) {
        SpringApplication.run(UserRegister.class, args);
    }
}
