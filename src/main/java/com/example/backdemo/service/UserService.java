package com.example.backdemo.service;
import com.example.backdemo.User;

import java.util.List;

public interface UserService {
    boolean registerUser(User user);

    List<User> listUsers();
}
