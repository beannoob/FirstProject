package org.example.annotation;

import  java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * JWT 认证注解
 * 用于标记需要验证 JWT Token 的方法
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface JwtAuthentication {
    
    /**
     * 是否必须验证token（默认为true）
     */
    boolean required() default true;
    
    /**
     * 可以访问的角色列表（暂未实现角色验证）
     */
    String[] roles() default {};
}