package com.example.backdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.backdemo.entity.User;
import org.apache.ibatis.annotations.Mapper;

// 数据访问层
// 告诉 Spring Boot，这是一个操作数据库的接口，启动时要把它扫描并生成代理对象交给容器管理。
@Mapper
public interface UserMapper extends BaseMapper<User> {

}
