package com.example.backdemo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.backdemo.common.BusinessException;
import com.example.backdemo.entity.Permission;
import com.example.backdemo.entity.Role;
import com.example.backdemo.entity.RolePermission;
import com.example.backdemo.entity.UserRole;
import com.example.backdemo.mapper.PermissionMapper;
import com.example.backdemo.mapper.RoleMapper;
import com.example.backdemo.mapper.RolePermissionMapper;
import com.example.backdemo.mapper.UserRoleMapper;
import com.example.backdemo.vo.UserAuthVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class RbacService {
    @Autowired
    private UserRoleMapper userRoleMapper;
    @Autowired
    private RoleMapper roleMapper;
    @Autowired
    private RolePermissionMapper rolePermissionMapper;
    @Autowired
    private PermissionMapper permissionMapper;

    //    给新用户绑定默认角色 USER
    public void bindDefaultRole(Long userId) {
//        查默认角色
        QueryWrapper<Role> wrapper = new QueryWrapper<>();
        wrapper.eq("role_code", "USER");
        Role role = roleMapper.selectOne(wrapper);

        if (role == null) {
            throw new BusinessException("默认角色USER不存在，请检查初始化数据");
        }
// 防止重复绑定 判断这个用户是不是绑定过这个角色
        QueryWrapper<UserRole> existsWrapper = new QueryWrapper<>();
        existsWrapper.eq("user_id", userId)
                .eq("role_id", role.getId());
        Long count = userRoleMapper.selectCount(existsWrapper);
        if (count > 0) {
            return;
        }
//        插入关联
        userRoleMapper.insert(new UserRole(userId, role.getId()));
    }

    //    查用户启用的角色列表
    private List<Role> getEnabledRolesByUserId(Long userId) {
        QueryWrapper<UserRole> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        List<UserRole> userRoles = userRoleMapper.selectList(wrapper);
        if (userRoles.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> roleIds = userRoles.stream().map((UserRole::getRoleId)).distinct().toList();
        List<Role> roles = roleMapper.selectBatchIds(roleIds);
        return roles.stream().filter(r -> Integer.valueOf(1).equals(r.getStatus())).toList();
    }

    //    查询用户拥有的启用状态的角色编码
    public List<String> getRoleCodesByUserId(Long userId) {
        return getEnabledRolesByUserId(userId).stream().map(Role::getRoleCode).toList();
    }

    //    算出用户最终拥有的启用状态权限编码集合（多角色权限合并、去重），如 ["user:page", "user:detail"]。
    public List<String> getPermissionCodesByUserId(Long userId) {
        List<Role> roles = getEnabledRolesByUserId(userId);
        if (roles.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> roleIds = roles.stream().map(Role::getId).toList();

        QueryWrapper<RolePermission> rpWrapper = new QueryWrapper<>();
        rpWrapper.in("role_id", roleIds);
        List<RolePermission> rolePermissions = rolePermissionMapper.selectList(rpWrapper);
        if (rolePermissions.isEmpty()) {
            return Collections.emptyList();
        }

        List<Long> permissionIds = rolePermissions.stream().map(RolePermission::getpermissionId).distinct().toList();

//        权限id - 权限编码

        List<Permission> permissions = permissionMapper.selectBatchIds(permissionIds);
        return permissions.stream().filter(p -> Integer.valueOf(1).equals(p.getStatus()))
                .map(Permission::getPermCode)
                .distinct().toList();

    }

//    返回角色编码+列表
    public UserAuthVo getUserAuth(Long userId){
        return new UserAuthVo(getRoleCodesByUserId(userId), getPermissionCodesByUserId(userId));
    }
}
