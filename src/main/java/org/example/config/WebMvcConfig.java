package org.example.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC 配置类
 * 配置URL映射和静态资源访问
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // 将 /login 路径重定向到静态登录页面（使用 redirect 而不是 forward）
        registry.addRedirectViewController("/login", "/login.html");
        registry.addRedirectViewController("/login/", "/login.html");
        
        // 将根路径重定向到登录页面
        registry.addRedirectViewController("/", "/login.html");
        registry.addRedirectViewController("", "/login.html");
        
        // 仪表板页面（使用 redirect 而不是 forward）
        registry.addRedirectViewController("/dashboard", "/dashboard.html");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 添加更完整的静态资源配置
        // 允许直接访问根路径下的静态资源
        registry.addResourceHandler("/")
                .addResourceLocations("classpath:/static/");
        
        // 允许访问/static/路径下的所有静态资源
        registry.addResourceHandler("/static/**")
                .addResourceLocations("classpath:/static/")
                .setCachePeriod(0); // 开发环境禁用缓存
        
        // 允许直接访问HTML文件
        registry.addResourceHandler("/*.html")
                .addResourceLocations("classpath:/static/");
    }
}