package com.example.backdemo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.backdemo.User;
import com.example.backdemo.common.BusinessException;
import com.example.backdemo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
// Service 实现类 业务层
@Service // 告诉 Spring 这是一个服务类（大厨）
public class UserServiceImpl implements UserService {

//    依赖注入
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public boolean registerUser(User user) {
        String password = user.getPassword();
        String username = user.getUsername();
//        if(username == null || username.trim().isEmpty()){
//            throw new BusinessException("用户名必填");
//        }
//        if(password == null || password.trim().isEmpty()){
//            throw new BusinessException("密码必须");
//        }
        // 1、检查用户名是否存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", user.getUsername());

        Long count = userMapper.selectCount(queryWrapper);

        if (count > 0){
            //  用户名已存在，注册失败 抛异常
            throw new BusinessException("用户名已存在");
        }


      // 🌟 核心改动：把前端传来的明文密码，加密成乱码再存！
        String rawPassword = user.getPassword();
        String encryptedPassword = passwordEncoder.encode(rawPassword);
        user.setPassword(encryptedPassword);
        //   2、 插入数据库
        int result = userMapper.insert(user);
        return result > 0 ;
    }

    @Override
    public List<User> listUsers() {
        // 查询所有
        return userMapper.selectList(null);
    }
}
