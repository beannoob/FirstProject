package org.example.interceptor;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.PrintWriter;

/**
 * 通用JWT认证拦截器模板
 * 适用于大部分Spring Boot项目
 */
public class GenericJwtInterceptor implements HandlerInterceptor {

    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";
    private static final String SECRET_KEY = "your-secret-key"; // ⚠️ 应该从配置文件读取
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 检查HandlerMethod（通用）
        if (!(handler instanceof org.springframework.web.method.HandlerMethod)) {
            return true;
        }
        
        try {
            // 2. 提取Token（通用）
            String token = extractToken(request);
            if (token == null) {
                sendError(response, "Missing token");
                return false;
            }
            
            // 3. 验证Token（通用）
            DecodedJWT jwt = verifyToken(token);
            if (jwt == null) {
                sendError(response, "Invalid token");
                return false;
            }
            
            // 4. 提取用户信息（项目定制）
            Long userId = jwt.getClaim("userId").asLong(); // 或 sub, user_id 等
            String email = jwt.getClaim("email").asString();
            
            if (userId == null) {
                sendError(response, "Invalid user info");
                return false;
            }
            
            // 5. 设置上下文（项目定制）
            request.setAttribute("currentUserId", userId);
            request.setAttribute("currentUserEmail", email);
            
            return true;
            
        } catch (Exception e) {
            sendError(response, "Token validation failed: " + e.getMessage());
            return false;
        }
    }
    
    private String extractToken(HttpServletRequest request) {
        String authHeader = request.getHeader(AUTHORIZATION_HEADER);
        if (authHeader != null && authHeader.startsWith(BEARER_PREFIX)) {
            return authHeader.substring(BEARER_PREFIX.length());
        }
        return request.getParameter("token");
    }
    
    private DecodedJWT verifyToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);
            JWTVerifier verifier = JWT.require(algorithm).build();
            return verifier.verify(token);
        } catch (Exception e) {
            return null;
        }
    }
    
    private void sendError(HttpServletResponse response, String message) throws Exception {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        
        String jsonResponse = String.format(
            "{\"code\": 401, \"message\": \"%s\", \"timestamp\": %d}", 
            message, System.currentTimeMillis()
        );
        
        try (PrintWriter writer = response.getWriter()) {
            writer.write(jsonResponse);
            writer.flush();
        }
    }
}