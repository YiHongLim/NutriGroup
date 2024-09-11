package coms309;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
class WelcomeController {


    // This is a simple example of a REST controller that returns a welcome message with the current time.
    @GetMapping("/")
    public String welcome() {
        return "Hello and welcome to COMS 309 from Yihong. The current time is: " + java.time.LocalDateTime.now();
    }

    // This is a simple example of a REST controller that returns a welcome message with a conditional statement based on the length of the name.
    @GetMapping("/{name}")
    public String welcome(@PathVariable String name) {
        if (name.length() > 5) {
            return "Hello " + name + ", your name is longer than 5 characters.";
        } else {
            return "Hello " + name + ", your name is 5 characters or less.";
        }
    }



}
