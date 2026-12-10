package com.example.backdemo;

import com.example.backdemo.common.Result;
import com.example.backdemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController  // 控制层
@RequestMapping("/user")  // 定义请求的前缀
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register") // Post请求
    public Result<String> register(@Valid @RequestBody User user) {
        boolean success = userService.registerUser(user);
        if (success) {
            return Result.success("注册成功");
        } else {
            return Result.error("注册失败");
        }

    }

    @GetMapping ("/list") // Get请求
    public Result<List<User>> list() {
        List<User> userList = userService.listUsers();
        return Result.success(userList);
    }

}
