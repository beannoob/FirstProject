package org.example.config;

import org.example.flyway.FlywayRepair;
import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.FlywayException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Flyway自动修复配置类
 * 在Spring Boot应用启动后自动执行Flyway repair操作
 */
@Configuration
public class FlywayAutoRepairConfig {
    
    private static final Logger logger = LoggerFactory.getLogger(FlywayAutoRepairConfig.class);
    
    /**
     * 创建Flyway自动修复的CommandLineRunner
     * 只有当配置文件中设置了spring.flyway.auto-repair=true时才会启用
     */
    @Bean
    @ConditionalOnProperty(name = "spring.flyway.auto-repair", havingValue = "true")
    public CommandLineRunner flywayAutoRepairRunner() {
        return new FlywayAutoRepairRunner();
    }
    
    /**
     * Flyway自动修复执行器
     */
    private static class FlywayAutoRepairRunner implements CommandLineRunner {
        
        @Override
        public void run(String... args) throws Exception {
            logger.info("=== 开始执行Flyway自动修复 ===");
            
            try {
                // 使用FlywayRepair类的静态方法进行修复
                FlywayRepair.performAutoRepair();
                
                logger.info("=== Flyway自动修复完成 ===");
                
            } catch (FlywayException e) {
                logger.error("Flyway自动修复失败: {}", e.getMessage(), e);
                throw e;
            } catch (Exception e) {
                logger.error("执行Flyway自动修复时发生未知错误: {}", e.getMessage(), e);
                throw e;
            }
        }
    }
}