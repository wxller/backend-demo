package com.example.backdemo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.backdemo.User;
import com.example.backdemo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // 告诉 Spring 这是一个服务类（大厨）
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public boolean registerUser(User user) {
        // 1、检查用户名是否存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", user.getUsername());

        Long count = userMapper.selectCount(queryWrapper);

        if (count > 0){
//            用户名已存在，注册失败 抛异常
            return false;
        }
//       2、 插入数据库
        int result = userMapper.insert(user);
        return result > 0 ;
    }

    @Override
    public List<User> listUsers() {
        // 查询所有
        return userMapper.selectList(null);
    }
}
