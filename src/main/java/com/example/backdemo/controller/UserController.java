package com.example.backdemo.controller;

import com.example.backdemo.annotation.RequirePermission;
import com.example.backdemo.common.PageResult;
import com.example.backdemo.common.Result;
import com.example.backdemo.common.UserContext;
import com.example.backdemo.dto.*;
import com.example.backdemo.service.RbacService;
import com.example.backdemo.service.UserService;
import com.example.backdemo.vo.LoginVo;
import com.example.backdemo.vo.UserAuthVo;
import com.example.backdemo.vo.UserVo;
import org.apache.juli.logging.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController  // 控制层
@RequestMapping("/user")  // 定义请求的前缀
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private RbacService rbacService;

    @PostMapping("/register") // 注册：POST /user/register，Body 传 JSON
    public Result<String> register(@Valid @RequestBody UserRegisterDTO user) {
//     @Valid   触发器：加上它，Spring 才会去检查 DTO 上的规则
        userService.registerUser(user);
        return Result.success("注册成功");
    }

    @GetMapping("/page") // Get请求
    @RequirePermission("user:page")
    public Result<PageResult<UserVo>> page(UserQueryDTO query) {
        return Result.success(userService.listUsers(query));
    }

    @GetMapping("/{id}")
    @RequirePermission("user:detail")
    public Result<UserVo> detail(@PathVariable Long id) { // @PathVariable：从 URL 路径 /use
        return Result.success(userService.getUserDetail(id));
    }

    @DeleteMapping("/{id}")
    @RequirePermission("user:delete")
    public Result<String> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return Result.success("删除成功");
    }

    @PutMapping("/{id}")
    @RequirePermission("user:update")
    public Result<String> update(@PathVariable Long id, @Valid @RequestBody UserUpdateDTO dto) {
        userService.updateUser(id,
                               dto);
        return Result.success("更新成功");
    }

    @PutMapping("/{id}/status")
    @RequirePermission("user:update")
    public Result<String> updateStatus(@PathVariable Long id, @Valid @RequestBody UserStatusDTO dto) {
        userService.updateUserStatus(id,
                                     dto);
        return Result.success("状态更新成功");
    }

    @PostMapping("/login")
    public Result<LoginVo> login(@Valid @RequestBody UserLoginDTO dto) {
        LoginVo userInfo = userService.login(dto);
        return Result.success(userInfo);
    }

    @GetMapping("/me")
    public Result<UserVo> me() {
        Long userId = UserContext.getUserId();
        return Result.success(userService.getUserDetail(userId));
    }

    @GetMapping("/permissions")
    public Result<UserAuthVo> permissions(){
        Long userId = UserContext.getUserId();
        return Result.success(rbacService.getUserAuth(userId));
    }
}
