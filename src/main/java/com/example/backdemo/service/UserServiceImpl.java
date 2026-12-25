package com.example.backdemo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backdemo.common.TokenStore;
import com.example.backdemo.dto.*;
import com.example.backdemo.entity.User;
import com.example.backdemo.common.BusinessException;
import com.example.backdemo.common.PageResult;
import com.example.backdemo.mapper.UserMapper;
import com.example.backdemo.vo.LoginVo;
import com.example.backdemo.vo.UserVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

// Service 实现类 业务层
@Service // 告诉 Spring 这是一个服务类（大厨）
public class UserServiceImpl implements UserService {

//    依赖注入
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private TokenStore tokenStore;

    @Autowired
    private RbacService rbacService;

    @Override
    @Transactional // 事务： 用户插入和绑定角色要么都成功 要么都回滚
    public void registerUser(UserRegisterDTO dto) {
//      查重 → 组装 User → 加密密码 → insert → 拿回填 id → 绑定默认角色。
        // 1、检查用户名是否存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", dto.getUsername());

        Long count = userMapper.selectCount(queryWrapper);

        if (count > 0){
            //  用户名已存在，注册失败 抛异常
            throw new BusinessException("用户名已存在");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        // 🌟 核心改动：把前端传来的明文密码，加密成乱码再存！
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setStatus(1);
        user.setIsDeleted(0L);
        //   2、 插入数据库
        userMapper.insert(user);

//        绑定默认角色
        rbacService.bindDefaultRole(user.getId());
    }

    @Override
    public PageResult<UserVo> listUsers(UserQueryDTO query) {
//        构造分页对象 当前页码 每页条数
        Page<User> page = new Page<>(query.getPageNum(),query.getPageSize());
//        构造查询条件
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        if(query.getKeyword() !=null && !query.getKeyword().trim().isEmpty()){
            wrapper.like("username", query.getKeyword().trim());
//            like = 模糊匹配username
        }

        if(query.getStatus() != null){
            wrapper.eq("status", query.getStatus());
        }
//        按创建时间倒序
        wrapper.orderByDesc("create_time"); //

//        真执行分页查询

        Page<User> userPage = userMapper.selectPage(page, wrapper);

        List<UserVo> voList = userPage.getRecords().stream().map(this::toVo).collect(Collectors.toList());

        return new PageResult<>(userPage.getTotal(),userPage.getCurrent(),userPage.getSize(),voList);
    }
//    entity -> Vo的转换
    private UserVo toVo(User user) {
        UserVo vo = new UserVo();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setStatus(user.getStatus());
        vo.setStatusDesc(Integer.valueOf(1).equals(user.getStatus()) ? "启用": "禁用");
        vo.setCreateTime(user.getCreateTime());
        return vo;
    }
    @Override
    public UserVo getUserDetail(Long id){
        User user = userMapper.selectById(id);
        if(user == null){
            throw new BusinessException("用户不存在");
        }
        return toVo(user);
    }
    @Override
    public void deleteUser(Long id){
        User user = userMapper.selectById(id);
        if(user == null){
            throw new BusinessException("用户不存在");
        }

        // @TableLogic delval="id" 会生成：
        // UPDATE user SET is_deleted = id WHERE id = ? AND is_deleted = 0
        userMapper.deleteById(id);
    }
    @Override
    public void updateUserStatus(Long id, UserStatusDTO dto){
        User user = userMapper.selectById(id);
        if(user == null){
            throw new BusinessException("用户不存在");
        }
        user.setStatus(dto.getStatus());
        userMapper.updateById(user);
    }
    @Override
    public void updateUser(Long id, UserUpdateDTO dto){
        User user = userMapper.selectById(id);
        if(user == null){
            throw new BusinessException("用户不存在");
        }
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", dto.getUsername()).ne("id", id); // ne不等于
        Long count = userMapper.selectCount(wrapper);
        if(count >0) {
            throw new BusinessException("用户名已存在");
        }

        user.setUsername(dto.getUsername());
        user.setStatus(dto.getStatus());

        userMapper.updateById(user);
    }

    @Override
    public LoginVo login(UserLoginDTO dto){
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", dto.getUsername());

        User user = userMapper.selectOne(wrapper);
//        passwordEncoder.matches(明文, 密文)：BCrypt 校验密码，之前注册时 encode 加密，现在用 matches 比对，不能反向解密。
        if(user == null || !passwordEncoder.matches(dto.getPassword(), user.getPassword())){
            throw new BusinessException("用户名密码错误");
        }
        if(!Integer.valueOf(1).equals(user.getStatus())){
            throw new BusinessException("账号已禁用，请联系管理员");
        }
        String token = tokenStore.createToken(user.getId());
        return new LoginVo(token, toVo(user));
    }
}
