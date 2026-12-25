package com.example.backdemo.service;
import com.example.backdemo.common.PageResult;
import com.example.backdemo.dto.*;
import com.example.backdemo.vo.LoginVo;
import com.example.backdemo.vo.UserVo;

public interface UserService {
//    注册 入参用dto
    void registerUser(UserRegisterDTO user);
// 分页+多条件查询
    PageResult<UserVo> listUsers(UserQueryDTO query);

    UserVo getUserDetail(Long id);

    void deleteUser(Long id);

    void updateUser(Long id, UserUpdateDTO dto);
    void updateUserStatus(Long id, UserStatusDTO dto);
    LoginVo login(UserLoginDTO dto);
}
