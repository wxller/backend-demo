package com.example.backdemo;


import javax.validation.constraints.NotBlank;

public class User {
    private Long id;
    @NotBlank(message = "用户名必须")
    private  String username;
    @NotBlank(message = "密码必须")
    private  String password;
    public User() {
    }
    public  Long getId() { return id;};
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
