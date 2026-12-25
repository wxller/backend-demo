package com.example.backdemo.common;
//未登录/ token 失效属于认证异常，单独定义一个异常，全局处理器才能精准返回 401
public class UnauthorizedException extends RuntimeException{
    public UnauthorizedException(String message){
        super(message);
    }
}
