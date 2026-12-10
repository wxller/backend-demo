package com.example.backdemo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.backdemo.mapper") // 加上这一行，自动扫描该包下的所有 Mapper
public class BackdemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackdemoApplication.class, args);
    }

}
