package com.example.backdemo;

import com.example.backdemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String register(@RequestParam String name, @RequestParam String password) {

        User user = new User();
        user.setUsername(name);
        user.setPassword(password);
        boolean success = userService.registerUser(user);

        return success ? "注册成功" : "注册失败";
    }

    @GetMapping ("/list")
    public List<User> list() {
        return userService.listUsers();
    }

}
