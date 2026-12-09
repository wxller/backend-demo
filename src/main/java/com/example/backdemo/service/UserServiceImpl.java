package com.example.backdemo.service;

import com.example.backdemo.User;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public  String registerUser(User user) {

        return "【Service层处理成功】收到用户：" + user.getUsername() + "，ID：" + user.getId();
    }
}
