package com.example.backdemo;

import com.example.backdemo.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @Autowired
    private UserServiceImpl userService;

    @GetMapping("/hello")
    public String hello(@RequestParam String name) {
        return "hello, " + name;
    }

    @PostMapping("/user")
    public String createUser(@RequestBody User user) {
        return  userService.registerUser(user);
    }

}
