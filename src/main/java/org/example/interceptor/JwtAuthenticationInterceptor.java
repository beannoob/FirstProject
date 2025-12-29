package org.example.interceptor;

import org.example.annotation.JwtAuthentication;
import org.example.context.JwtAuthenticationContext;
import org.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

/**
 * JWT 认证拦截器
 * 用于验证 JWT Token 并设置用户上下文
 */
@Component
public class JwtAuthenticationInterceptor implements HandlerInterceptor {

    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 检查是否是HandlerMethod（控制器方法）
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        
        HandlerMethod handlerMethod = (HandlerMethod) handler;
        
        // 检查是否需要JWT认证
        JwtAuthentication jwtAuthentication = getJwtAuthenticationAnnotation(handlerMethod);
        if (jwtAuthentication == null || !jwtAuthentication.required()) {
            return true; // 不需要认证，继续执行
        }
        
        try {
            // 从请求头中获取Token
            String token = extractTokenFromRequest(request);
            
            if (token == null || token.trim().isEmpty()) {
                sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Token不存在");
                return false;
            }
            
            // 验证Token有效性
            if (!jwtUtil.validateToken(token)) {
                sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Token无效或已过期");
                return false;
            }
            
            // 从Token中提取用户信息
            Long userId = jwtUtil.getUserIdFromToken(token);
            String email = jwtUtil.getEmailFromToken(token);
            
            if (userId == null || email == null) {
                sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Token中用户信息无效");
                return false;
            }
            
            // 设置用户上下文
            JwtAuthenticationContext.UserContext userContext = new JwtAuthenticationContext.UserContext(userId, email);
            JwtAuthenticationContext.setCurrentUser(userContext);
            
            // 添加跨域支持
            response.setHeader("Access-Control-Allow-Origin", "*");
            response.setHeader("Access-Control-Allow-Headers", "Authorization, Content-Type");
            response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            response.setHeader("Access-Control-Max-Age", "86400");
            
            return true;
            
        } catch (Exception e) {
            sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Token验证失败: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 请求完成后清理上下文，避免内存泄漏
        JwtAuthenticationContext.clear();
    }
    
    /**
     * 获取HandlerMethod上的JWT认证注解
     */
    private JwtAuthentication getJwtAuthenticationAnnotation(HandlerMethod handlerMethod) {
        // 首先检查方法上的注解
        JwtAuthentication annotation = handlerMethod.getMethodAnnotation(JwtAuthentication.class);
        if (annotation != null) {
            return annotation;
        }
        
        // 如果方法上没有注解，检查类上的注解
        return handlerMethod.getBeanType().getAnnotation(JwtAuthentication.class);
    }
    
    /**
     * 从请求头中提取Token
     */
    private String extractTokenFromRequest(HttpServletRequest request) {
        String authHeader = request.getHeader(AUTHORIZATION_HEADER);
        
        if (authHeader != null && authHeader.startsWith(BEARER_PREFIX)) {
            return authHeader.substring(BEARER_PREFIX.length());
        }
        
        // 也可以从请求参数中获取token（备用方案）
        String tokenFromParam = request.getParameter("token");
        if (tokenFromParam != null && !tokenFromParam.trim().isEmpty()) {
            return tokenFromParam.trim();
        }
        
        return null;
    }
    
    /**
     * 发送错误响应
     */
    private void sendErrorResponse(HttpServletResponse response, int statusCode, String message) throws Exception {
        response.setStatus(statusCode);
        response.setContentType("application/json;charset=UTF-8");
        
        String errorResponse = String.format("{\"code\": %d, \"message\": \"%s\", \"data\": null}", 
                                           statusCode == 401 ? 401 : 403, message);
        
        try (PrintWriter writer = response.getWriter()) {
            writer.write(errorResponse);
            writer.flush();
        }
    }
}