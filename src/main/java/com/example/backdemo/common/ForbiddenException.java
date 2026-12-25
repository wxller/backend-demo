package com.example.backdemo.common;

public class ForbiddenException extends  RuntimeException{
    public ForbiddenException(String message){
        super(message);
    }
}
