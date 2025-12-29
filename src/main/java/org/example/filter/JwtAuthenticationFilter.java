package org.example.filter;

import org.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * JWT认证过滤器，用于在Spring Security中验证JWT令牌
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    /**
     * 过滤器核心方法，处理请求并验证JWT令牌
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param filterChain 过滤器链
     * @throws ServletException Servlet异常
     * @throws IOException IO异常
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 从请求头获取令牌
        String authorizationHeader = request.getHeader("Authorization");
        String username = null;
        String jwt = null;

        // 检查请求头是否包含Bearer令牌
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            // 提取JWT令牌
            jwt = authorizationHeader.substring(7);
            try {
                // 先验证 token 是否有效（不依赖用户详情）
                if (jwtUtil.validateToken(jwt)) {
                    // 从令牌中提取用户名
                    username = jwtUtil.extractUsername(jwt);
                } else {
                    logger.warn("JWT令牌无效或已过期");
                }
            } catch (Exception e) {
                // 令牌无效或已过期
                logger.error("JWT令牌解析失败: " + e.getMessage());
            }
        }

        // 验证令牌并设置认证信息
        if (username != null && jwt != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            try {
                // 加载用户详情
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                
                // 验证令牌是否有效（再次验证，确保用户名匹配）
                if (jwtUtil.validateToken(jwt, userDetails.getUsername())) {
                    // 创建认证令牌
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities());
                    
                    // 设置认证详情
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    
                    // 将认证信息设置到SecurityContext中
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    logger.debug("JWT认证成功，用户: " + username);
                } else {
                    logger.warn("JWT令牌验证失败，用户名不匹配: " + username);
                }
            } catch (UsernameNotFoundException e) {
                // 用户不存在，但不阻止请求（让其他过滤器或拦截器处理）
                logger.warn("用户不存在: " + username);
            } catch (Exception e) {
                // 其他异常，记录日志但不阻止请求
                logger.error("JWT认证过程中发生错误: " + e.getMessage(), e);
            }
        }
        
        // 继续过滤器链
        filterChain.doFilter(request, response);
    }
}