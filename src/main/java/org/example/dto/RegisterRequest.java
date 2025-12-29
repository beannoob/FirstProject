package org.example.dto;

/**
 * 用户注册请求DTO
 * 用于封装用户注册请求的数据
 */
public class RegisterRequest {
    
    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    
    // Getter 和 Setter 方法
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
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
    
    public String getConfirmPassword() {
        return confirmPassword;
    }
    
    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
    
    /**
     * 验证密码和确认密码是否一致
     * @return 如果密码一致返回true，否则返回false
     */
    public boolean isPasswordMatch() {
        return this.password != null && this.password.equals(this.confirmPassword);
    }
}