package com.example.backdemo.common;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenStore {
    private final Map<String, Long> tokenMap = new ConcurrentHashMap<>(); // 线程安全的 HashMap，多线程读写不会乱

    public String createToken(Long userId){
        String token = UUID.randomUUID().toString().replace("-","");
        tokenMap.put(token, userId);
        return token;
    }

    public Long getUserId(String token){
        if(!StringUtils.hasText(token)){
            return null;
        }
        return tokenMap.get(token);
    }
    public void removeToken(String token){
        tokenMap.remove(token);
    }
}
