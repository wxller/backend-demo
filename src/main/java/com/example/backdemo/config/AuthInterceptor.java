package com.example.backdemo.config;

import com.example.backdemo.annotation.RequirePermission;
import com.example.backdemo.common.ForbiddenException;
import com.example.backdemo.common.TokenStore;
import com.example.backdemo.common.UnauthorizedException;
import com.example.backdemo.common.UserContext;
import com.example.backdemo.service.RbacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor; // spring mvc拦截器接口

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@Component//自己写的普通组件类，不需要在里面用 @Bean 创建对象
public class AuthInterceptor implements HandlerInterceptor {
    @Autowired
    private TokenStore tokenStore;
    @Autowired
    private RbacService rbacService;
//    作用：登录校验通过后，再检查当前接口是否标注了 @RequirePermission，以及当前用户是否有该权限。

//    controller执行之前调用 返回true放行
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){
        if("OPTIONS".equalsIgnoreCase(request.getMethod())){
            return true;
        }

        String authHeader = request.getHeader("Authorization");
        if( authHeader ==null || !authHeader.startsWith("Bearer")){
            throw new UnauthorizedException("未登录或登录已过期");
        }

        String token = authHeader.substring("Bearer ".length()).trim();
        Long userId = tokenStore.getUserId(token);
        if(userId == null){
            throw new UnauthorizedException("未登录或登录已过期");
        }
        UserContext.setUserId(userId);
     // 权限校验：先看 Controller 方法/类上有没有 @RequirePermission

        if(handler instanceof HandlerMethod){
//            HandlerMethod：Spring MVC 对 Controller 方法的封装对象，能拿到方法注解、类注解。
            HandlerMethod handlerMethod = (HandlerMethod) handler;
//            getMethodAnnotation 取方法上的注解
            RequirePermission requirePermisson = handlerMethod.getMethodAnnotation(RequirePermission.class);

            if(requirePermisson == null){
//                取类上的注解
                requirePermisson = handlerMethod.getBeanType().getAnnotation(RequirePermission.class);
            }

            if(requirePermisson != null){
                String needPerm = requirePermisson.value();
                List<String> perms = rbacService.getPermissionCodesByUserId(userId);
                if(!perms.contains(needPerm)){
                    throw new ForbiddenException("无权限访问："+needPerm);
                }
            }
        }
        return true;
    }
     // 请求结束后调用 无论成功失败都会被调用
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex){
        UserContext.clear();
    }

}
