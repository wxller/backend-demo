package com.example.backdemo.entity;


import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

@TableName("user")
public class User {
    @TableId(type= IdType.ASSIGN_ID) // id 是主键，数据库自增，不手动 set
    private Long id;
    private String username;
    private String password;
    private Integer status;

    @TableLogic(value="0", delval = "id") //  删除改成逻辑删除：未删除值是0；删除时把该字段写成当前行主键id
    @TableField("is_deleted") // is 开头字段在 Java/Jackson 里有历史坑 所以为了防坑 要显示明确
    private Long isDeleted;

    @TableField(fill = FieldFill.INSERT) // 插入时自动填当前时间
    // updateTime 不写 @TableField("update_time")，MP 会自动找 update_time 驼峰转下划线
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(fill=FieldFill.INSERT_UPDATE) // 插入、更新都自动填值
    @JsonFormat(pattern =  "yyyy-MM-dd HH:mm:ss") // 日期转前端字符串格式
    private LocalDateTime updateTime;
    public User() {
    }
    public Long getId() { return id;};
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Long getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Long isDeleted) {
        this.isDeleted = isDeleted;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}
