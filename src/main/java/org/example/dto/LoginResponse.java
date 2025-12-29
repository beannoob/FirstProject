package org.example.dto;

import org.example.entity.User;

/**
 * 登录响应DTO
 * 包含登录结果、token和用户信息（不包含密码）
 */
public class LoginResponse {
    private boolean success;
    private String message;
    private String token;           // JWT Token
    private UserInfoDto user;       // ✅ 用户信息DTO（不包含密码）
    
    public LoginResponse() {}
    
    public LoginResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    
    public LoginResponse(boolean success, String message, String token, UserInfoDto user) {
        this.success = success;
        this.message = message;
        this.token = token;
        this.user = user;
    }
    
    // 静态工厂方法：从User实体创建LoginResponse
    public static LoginResponse success(String token, User user) {
        UserInfoDto userInfo = UserInfoDto.fromUser(user);
        return new LoginResponse(true, "登录成功", token, userInfo);
    }
    
    public static LoginResponse failed(String message) {
        return new LoginResponse(false, message);
    }
    
    // Getters and Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    
    public UserInfoDto getUser() { return user; }
    public void setUser(UserInfoDto user) { this.user = user; }
}

