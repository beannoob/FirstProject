package org.example.dto;

/**
 * 登录请求DTO
 */
public class LoginRequest {
    private String email;      // 邮箱或手机号
    private String password;    // 密码

    public LoginRequest() {
    }

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

