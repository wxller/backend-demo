package com.example.backdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.backdemo.entity.Permission;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PermissionMapper extends BaseMapper<Permission> {
}
