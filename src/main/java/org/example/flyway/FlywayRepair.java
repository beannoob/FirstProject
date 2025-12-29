package org.example.flyway;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.FlywayException;
import org.flywaydb.core.api.output.RepairResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * Flyway修复工具类
 * 提供数据库迁移修复功能，支持自动修复和手动修复
 */
public class FlywayRepair {
    
    private static final Logger logger = LoggerFactory.getLogger(FlywayRepair.class);
    
    // 数据库配置常量
    private static final String DB_URL = "jdbc:mysql://192.168.115.1:3306/medicine?useSSL=false&serverTimezone=UTC&characterEncoding=utf8&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "user";
    private static final String DB_PASSWORD = "root";
    private static final String SCHEMA = "medicine";
    private static final String[] SCRIPTS_LOCATIONS = {"classpath:db/migration"};
    
    /**
     * 自动修复方法 - 用于Spring Boot启动时调用
     */
    public static void performAutoRepair() {
        logger.info("开始执行Flyway自动修复操作...");
        performRepair(true); // 传入true表示是自动修复
    }
    
    /**
     * 手动修复方法 - 用于命令行执行
     */
    public static void performManualRepair() {
        logger.info("开始执行Flyway手动修复操作...");
        performRepair(false); // 传入false表示是手动修复
    }
    
    /**
     * 统一的修复执行方法
     */
    private static void performRepair(boolean isAuto) {
        try {
            // 打印修复开始信息
            if (isAuto) {
                logger.info("=== Flyway自动修复开始 ===");
            } else {
                System.out.println("=== Flyway手动修复开始 ===");
            }
            
            // 检查数据库连接
            if (!isDatabaseAvailable()) {
                String errorMsg = "数据库连接失败，无法执行Flyway修复";
                if (isAuto) {
                    logger.error(errorMsg);
                } else {
                    System.err.println(errorMsg);
                }
                throw new FlywayException(errorMsg);
            }
            
            // 配置并执行Flyway修复
            RepairResult result = configureAndRepairFlyway();
            
            // 打印修复结果
            printRepairResult(result, isAuto);
            
            // 修复成功日志
            String successMsg = isAuto ? "Flyway自动修复完成" : "Flyway手动修复完成";
            if (isAuto) {
                logger.info(successMsg);
            } else {
                System.out.println(successMsg);
            }
            
        } catch (FlywayException e) {
            String errorMsg = isAuto ? "Flyway自动修复失败" : "Flyway手动修复失败";
            if (isAuto) {
                logger.error("{}: {}", errorMsg, e.getMessage(), e);
            } else {
                System.err.println(errorMsg + ": " + e.getMessage());
                e.printStackTrace();
            }
            throw e;
        } catch (Exception e) {
            String errorMsg = isAuto ? "Flyway修复过程中发生未知错误" : "Flyway修复过程中发生未知错误";
            if (isAuto) {
                logger.error("{}: {}", errorMsg, e.getMessage(), e);
            } else {
                System.err.println(errorMsg + ": " + e.getMessage());
                e.printStackTrace();
            }
            throw new RuntimeException(errorMsg, e);
        }
    }
    
    /**
     * 配置并执行Flyway修复
     */
    private static RepairResult configureAndRepairFlyway() throws FlywayException {
        // 配置Flyway
        Flyway flyway = Flyway.configure()
                .dataSource(DB_URL, DB_USER, DB_PASSWORD)
                .schemas(SCHEMA)
                .locations(SCRIPTS_LOCATIONS)
                .baselineOnMigrate(true)
                .baselineVersion("1")
                .validateOnMigrate(true)
                .cleanDisabled(true) // 禁用clean操作，避免误删数据
                .load();
        
        // 打印配置信息
        printFlywayConfiguration();
        
        // 执行修复操作
        logger.info("正在执行Flyway修复...");
        RepairResult result = flyway.repair();
        
        return result;
    }
    
    /**
     * 检查数据库连接是否可用
     */
    private static boolean isDatabaseAvailable() {
        try (Connection conn = java.sql.DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            DatabaseMetaData metaData = conn.getMetaData();
            logger.info("数据库连接成功: {} {}", metaData.getDatabaseProductName(), metaData.getDatabaseProductVersion());
            return true;
        } catch (SQLException e) {
            logger.error("数据库连接失败: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * 打印Flyway配置信息
     */
    private static void printFlywayConfiguration() {
        logger.info("=== Flyway配置信息 ===");
        logger.info("数据库URL: {}", DB_URL);
        logger.info("数据库用户: {}", DB_USER);
        logger.info("数据库架构: {}", SCHEMA);
        logger.info("脚本位置: {}", String.join(", ", SCRIPTS_LOCATIONS));
        logger.info("===================");
    }
    
    /**
     * 打印修复结果
     */
    private static void printRepairResult(RepairResult result, boolean isAuto) {
        String prefix = isAuto ? "logger" : "System.out";
        
        if (result != null) {
            String message = "✅ Repair操作执行成功！";
            if (isAuto) {
                logger.info(message);
            } else {
                System.out.println(message);
            }
            
            // 打印详细信息
            String details = String.format("修复结果详情: %s", result.toString());
            if (isAuto) {
                logger.info(details);
            } else {
                System.out.println(details);
            }
        } else {
            String message = "⚠️ Repair操作返回空结果";
            if (isAuto) {
                logger.warn(message);
            } else {
                System.out.println(message);
            }
        }
    }
    
    /**
     * 静态main方法 - 保持向后兼容
     */
    public static void main(String[] args) {
        System.out.println("开始执行Flyway修复操作...");
        performManualRepair();
        System.out.println("Flyway修复操作完成！");
    }
}