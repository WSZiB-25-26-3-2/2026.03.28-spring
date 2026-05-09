package pl.edu.wszib.spring.controllers;

import org.springframework.web.bind.annotation.*;
import pl.edu.wszib.spring.model.User;

@RestController
public class SimpleRestController {

    @GetMapping("/rest1")
    public User rest1() {
        return new User(
                "Janusz",
                "Kowalski",
                "janusz@gmail.com",
                "pass");
    }

    @PostMapping("/rest2")
    public User rest2(@RequestBody User user,
                      @RequestHeader("Headre1") String header) {
        System.out.println(user);
        user.setName("Janusz");
        System.out.println(header);
        return user;
    }
}
