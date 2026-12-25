package com.example.backdemo.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//作用：贴在 Controller 方法/类上，声明访问该接口需要的权限编码。
//实现步骤：定义注解，运行时保留，只能贴方法或类。
@Target({ElementType.METHOD, ElementType.TYPE}) // 可贴在方法或者类上
@Retention(RetentionPolicy.RUNTIME) // 运行时保留 拦截器反射才能读到（CLASS 会在运行时丢失）
public @interface RequirePermission {
    String value(); // 需要的权限编码 比如 user:page
}
