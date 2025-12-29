package org.example.controller;

import org.example.annotation.JwtAuthentication;
import org.example.context.JwtAuthenticationContext;
import org.example.dto.LoginRequest;
import org.example.dto.LoginResponse;
import org.example.dto.UserInfoDto;
import org.example.response.Result;
import org.example.service.IAuthService;
import org.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 * 处理登录、注册等认证相关请求
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin  // 使用默认的跨域配置
public class AuthController {

    @Autowired
    private IAuthService authService;
    
    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 用户登录
     * POST /api/auth/login
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request) {
        try {
            LoginResponse response = authService.login(request);
            
            if (response.isSuccess()) {
                // 登录成功，返回包含token和用户信息的数据
                return Result.success(response, response.getMessage());
            } else {
                // 登录失败，返回错误消息
                return Result.error(response.getMessage());
            }
        } catch (Exception e) {
            // 系统异常处理
            return Result.error("登录失败: " + e.getMessage());
        }
    }

    /**
     * 验证Token有效性
     * GET /api/auth/verify
     */
    @GetMapping("/verify")
    @JwtAuthentication
    public Result<String> verifyToken() {
        try {
            if (JwtAuthenticationContext.isAuthenticated()) {
                return Result.success("Token验证成功", "用户已认证");
            } else {
                return Result.error("Token验证失败");
            }
        } catch (Exception e) {
            return Result.error("Token验证失败: " + e.getMessage());
        }
    }

    /**
     * 获取当前用户资料
     * GET /api/auth/profile
     */
    @GetMapping("/profile")
    @JwtAuthentication
    public Result<UserInfoDto> getCurrentUserProfile() {
        try {
            if (JwtAuthenticationContext.isAuthenticated()) {
                Long userId = JwtAuthenticationContext.getCurrentUserId();
                String email = JwtAuthenticationContext.getCurrentUserEmail();
                
                UserInfoDto userInfo = UserInfoDto.builder()
                        .id(userId)
                        .email(email)
                        .build();
                        
                return Result.success(userInfo, "获取用户资料成功");
            } else {
                return Result.error("未认证用户");
            }
        } catch (Exception e) {
            return Result.error("获取用户资料失败: " + e.getMessage());
        }
    }

    /**
     * 刷新Token
     * POST /api/auth/refresh
     */
    @PostMapping("/refresh")
    @JwtAuthentication
    public Result<String> refreshToken(@RequestBody(required = false) String requestBody) {
        try {
            if (JwtAuthenticationContext.isAuthenticated()) {
                Long userId = JwtAuthenticationContext.getCurrentUserId();
                String email = JwtAuthenticationContext.getCurrentUserEmail();
                
                String newToken = jwtUtil.generateToken(userId, email);
                
                return Result.success(newToken, "Token刷新成功");
            } else {
                return Result.error("未认证用户");
            }
        } catch (Exception e) {
            return Result.error("Token刷新失败: " + e.getMessage());
        }
    }

    /**
     * 登出用户
     * POST /api/auth/logout
     */
    @PostMapping("/logout")
    @JwtAuthentication
    public Result<String> logout() {
        try {
            // 这里可以实现token黑名单机制
            // 目前只是简单地返回成功，客户端应该删除本地保存的token
            return Result.success("登出成功");
        } catch (Exception e) {
            return Result.error("登出失败: " + e.getMessage());
        }
    }
}

