package com.example.backdemo.common;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice // 告诉Spring 这里是全局异常处理 拦截所有Controller
public class GlobalExceptionHandler {
//    `1.拦截所有位置的 比如空指针 数据库断链
    @ExceptionHandler(Exception.class) // 抓取Exception 类型异常
    public Result<String> handleException(Exception e) {
        // 关于 Result 类 Java 的规则：同一个包下的类，互相使用是不需要 import 的
        e.printStackTrace();

        return Result.error("系统内部异常，请联系管理员");
    }
    @ExceptionHandler(BusinessException.class)
    public Result<String> handleBusinessException(BusinessException e) {
        return Result.error(e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    // 专门处理@NotBlank等异常
    public Result<String> handleValidationException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        return Result.error(message);
    }
}
