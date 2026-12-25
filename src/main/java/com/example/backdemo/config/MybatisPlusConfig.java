package com.example.backdemo.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//用 @Configuration：
//
//类里定义了 @Bean 方法（装配第三方类、插件、拦截器注册等）
@Configuration
public class MybatisPlusConfig {
    @Bean

    public MybatisPlusInterceptor mybatisPlusInterceptor(){
//        拦截器管理器
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor(); // 创建插件总管
//       添加 分页拦截器，按 MySQL 语法拼 LIMIT
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL)); // 挂分页插件
        return interceptor; // 交给 Spring 管理
    }
}
