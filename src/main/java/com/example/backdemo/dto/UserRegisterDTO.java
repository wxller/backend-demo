package com.example.backdemo.dto;

import javax.validation.constraints.NotBlank;

//前端 → 后端 只放注册允许传的：username、password 只收允许字段
public class UserRegisterDTO {
//  @NotBlank 放这里是 因为校验的是“前端入参”，不是“数据库实体”。 @NotBlank 只校验接口入参
    @NotBlank(message = "用户名不能为空")
    private String username;
    @NotBlank(message = "密码必须")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
