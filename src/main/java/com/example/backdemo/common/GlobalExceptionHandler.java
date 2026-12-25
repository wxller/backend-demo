package com.example.backdemo.common;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice // 告诉Spring 这里是全局异常处理 拦截所有Controller
public class GlobalExceptionHandler {
//    `1.拦截所有位置的 比如空指针 数据库断链
    @ExceptionHandler(Exception.class) // 抓取Exception 类型异常
    public Result<String> handleException(Exception e) {
        // 关于 Result 类 Java 的规则：同一个包下的类，互相使用是不需要 import 的
        e.printStackTrace();

        return Result.error(500,"系统内部异常，请联系管理员");
    }
    @ExceptionHandler(BusinessException.class)
    public Result<String> handleBusinessException(BusinessException e) {
        return Result.error(500,e.getMessage());
    }

//    捕获器：校验失败后抛这个异常，全局接住返回 Result.error
    @ExceptionHandler(MethodArgumentNotValidException.class)
    // 专门处理@NotBlank等异常
    public Result<String> handleValidationException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        try {
            return Result.error(500,message);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    @ExceptionHandler(DuplicateKeyException.class)
    public Result<String> handleDuplicateKey(DuplicateKeyException e){
        e.printStackTrace(); // 正式项目用 log.error("唯一键冲突", e)
        return Result.error(500,"数据已存在，请勿重复提交");
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public Result<String> handleDataIntegrity(DataIntegrityViolationException e) {
        e.printStackTrace();
        return Result.error(500,"数据不合法或违反唯一约束");
    }
    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED) // 它是给 HTTP 协议层 用的，让浏览器/Postman/axios 看到的 HTTP 状态码是 401，而不是默认的 200
    public Result<String> handleUnauthorized(UnauthorizedException e){
        return Result.error(401, e.getMessage());
    }

    @ExceptionHandler(ForbiddenException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public Result<String> handleForbidden(ForbiddenException e){
        return Result.error(403,e.getMessage());
    }
}
