package org.example;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Spring Boot 主启动类
 * 
 * &#064;SpringBootApplication  是一个组合注解，包含：
 * - @Configuration：标识这是一个配置类
 * - @EnableAutoConfiguration：启用Spring Boot自动配置
 * - @ComponentScan：启用组件扫描
 */
@SpringBootApplication
@MapperScan("org.example.mapper")  // 恢复Mapper扫描
@EnableScheduling  // 启用定时任务支持
public class SpringBootDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootDemoApplication.class, args);
        System.out.println("Spring Boot 应用已启动！依赖注入示例程序");
    }
}

