package com.example.backdemo.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component // 把这个类交给 Spring 管理，自动创建对象
public class MyMetaObjectHandler implements MetaObjectHandler {
    @Override
//   @TableField(fill = FieldFill.INSERT) 这个注解只是贴了个标签：“插入时这个字段要自动填”。但谁来填？填什么？——就是 MyMetaObjectHandler
    public void insertFill(MetaObject metaObject){
        this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
    }

    @Override
    public void updateFill(MetaObject metaObject){
        this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
    }

}
