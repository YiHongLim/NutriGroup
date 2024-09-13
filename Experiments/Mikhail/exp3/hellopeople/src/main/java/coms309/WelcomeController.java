package coms309;

import coms309.people.admin;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Simple Hello World Controller to display the string returned
 *
 * @author Vivek Bengre
 */

@RestController
class WelcomeController {

    @GetMapping("/")
    public String welcome() {
        return "Hello and welcome to COMS 309!!!";
    }

    @PostMapping("/admin")
    public String admin(@RequestBody admin Admin) {

        if(Admin.getUsername().equals("admin") && Admin.getPassword().equals("password")) {
            return "Welcome to admin page";

        }else {
            return "this is not the admin page";
        }
    }
}
