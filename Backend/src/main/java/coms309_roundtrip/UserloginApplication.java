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
@EntityScan(basePackages = {"coms309_roundtrip.user", "coms309_roundtrip.groups", "coms309_roundtrip.FoodTable", "coms309_roundtrip.messaging", "coms309_roundtrip.Notifications"})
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


}
