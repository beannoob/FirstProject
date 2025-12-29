package org.example.config;

import org.example.filter.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security配置类
 * 用于保护静态资源和API
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 禁用CSRF保护，因为我们使用JWT令牌
            .csrf(csrf -> csrf.disable())
            
            // 配置CORS，与WebConfig中的配置保持一致
            .cors(cors -> cors.disable()) // WebConfig中已有CORS配置
            
            // 配置请求授权规则
            .authorizeHttpRequests(authorize -> authorize
                // 允许访问登录相关页面和静态资源（HTML、CSS、JS、图片等）
                .requestMatchers("/*.html", "/static/**", "/login", "/login.html").permitAll()
                
                // 允许访问登录相关的API（不需要认证）
                .requestMatchers("/api/auth/login", "/api/auth/register", "/api/auth/refresh", "/api/users").permitAll()
                
                // 允许批量插入接口（不需要认证）
                .requestMatchers("/api/batch-insert/**", "/api/adr-reactions/batch").permitAll()
                
                // 允许统计接口（不需要认证）
                .requestMatchers("/api/adr-drug-reaction-statistics/**").permitAll()
                
                // 允许阳性判定接口（不需要认证）
                .requestMatchers("/api/adr-positive/**").permitAll()
                
                // 其他所有API请求需要认证（通过JWT，前端手动添加请求头）
                .requestMatchers("/api/**").authenticated()
                
                // 其他所有请求允许访问
                .anyRequest().permitAll()
            )
            
            // 添加JWT认证过滤器
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
            
            // 禁用表单登录（我们使用JWT，不需要Spring Security的表单登录）
            .formLogin(form -> form.disable())
            
            // 禁用HTTP Basic认证
            .httpBasic(httpBasic -> httpBasic.disable());
        
        return http.build();
    }
}
