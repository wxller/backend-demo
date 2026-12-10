package com.example.backdemo.config;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration // 必须有这个，Spring 才会把它当做配置类
public class SecurityConfig {

    @Bean // 必须有这个，Spring 才会把返回值放进容器里
    public BCryptPasswordEncoder passwordEncoder (){
        return new BCryptPasswordEncoder();
    }
}
