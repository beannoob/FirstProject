package org.example.service;

import org.example.dto.LoginRequest;
import org.example.dto.LoginResponse;

/**
 * 认证服务接口
 */
public interface IAuthService {
    
    /**
     * 用户登录
     * @param request 登录请求（包含邮箱/手机号和密码）
     * @return 登录响应（包含Token和用户信息）
     */
    LoginResponse login(LoginRequest request);
}

