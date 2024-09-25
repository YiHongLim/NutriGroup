package coms309;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
class WelcomeController {

    @GetMapping("/")
    public String welcome() {
        return "Hello and welcome to COMS 309";
    }

    @GetMapping("/{name}")
    public String welcome(@PathVariable String name) {

        return "Hello and welcome to COMS 309: " + name;
    }

    @GetMapping("/admin")
    public String welcome2() {
        return "Welcome to the administrator page";
    }

    @GetMapping("/api/setProfile")
    public String ProfileWelcome() {
        return "To set Profile go to api_test.http";
    }

    @PostMapping("/api/setProfile")
    public String receiveDate(@RequestBody Profile profile) {
        System.out.println(profile);

        System.out.println("UserName: " + profile.getUsername());
        System.out.println("Password: " + profile.getPassword());

        return "Profile successfully Created";
    }
}
