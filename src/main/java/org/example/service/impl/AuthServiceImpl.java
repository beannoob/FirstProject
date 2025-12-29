package org.example.service.impl;

import org.example.dto.LoginRequest;
import org.example.dto.LoginResponse;
import org.example.dto.UserInfoDto;
import org.example.entity.User;
import org.example.service.IAuthService;
import org.example.service.IUserService;
import org.example.util.JwtUtil;
import org.example.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;

/**
 * 认证服务实现类
 */
@Service
public class AuthServiceImpl implements IAuthService {

    @Autowired
    private IUserService userService;
    
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public LoginResponse login(LoginRequest request) {
        // 1. 验证输入
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            return LoginResponse.failed("邮箱或手机号不能为空");
        }
        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            return LoginResponse.failed("密码不能为空");
        }

        // 2. 查找用户（支持邮箱或手机号登录）
        User user = null;
        String identifier = request.getEmail().trim();
        


            user = userService.findByEmail(identifier);


        // 3. 验证用户是否存在
        if (user == null) {
            return LoginResponse.failed("用户不存在");
        }

        // 4. 验证密码
        String storedPassword = user.getPassword();
        String inputPassword = request.getPassword();
        
        // 判断密码是否已加密（BCrypt加密的密码以$2a$、$2b$或$2y$开头）
        boolean passwordMatches;
        if (storedPassword != null && storedPassword.startsWith("$2")) {
            // 密码已加密，使用BCrypt验证
            passwordMatches = PasswordUtil.matches(inputPassword, storedPassword);
        } else if (storedPassword != null && storedPassword.matches("^[a-fA-F0-9]{32}$")) {
            // 密码是32位十六进制字符，可能是MD5哈希
            String inputPasswordHash = md5(inputPassword);
            passwordMatches = inputPasswordHash.equals(storedPassword);
        } else {
            // 密码未加密（开发阶段），直接比较
            passwordMatches = inputPassword.equals(storedPassword);
        }

        if (!passwordMatches) {
            return LoginResponse.failed("密码错误");
        }

        // 5. 生成JWT Token
        String token = jwtUtil.generateToken(user.getId(), user.getEmail());

        // 6. 使用静态工厂方法创建响应，自动排除密码
        return LoginResponse.success(token, user);
    }

    /**
     * MD5哈希计算方法
     * @param input 原始字符串
     * @return MD5哈希值（32位小写十六进制）
     */
    private String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] array = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : array) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("MD5计算失败", e);
        }
    }
}

