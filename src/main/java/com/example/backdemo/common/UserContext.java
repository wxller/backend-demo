package com.example.backdemo.common;

public class UserContext {
//    每个线程独立的小抽屉 存当前请求的用户id
    private static final ThreadLocal<Long> CURRENT_USER_ID = new ThreadLocal<>();

    public static void setUserId(Long userId){
        CURRENT_USER_ID.set(userId);
    }

    public static Long getUserId(){
      return CURRENT_USER_ID.get();
    }
    public static void clear() {
        CURRENT_USER_ID.remove();
    }
}
