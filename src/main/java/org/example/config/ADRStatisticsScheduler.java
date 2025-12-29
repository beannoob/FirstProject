package org.example.config;

import org.example.service.ADRDrugReactionStatisticsService;
import org.example.service.ADRService;
import org.example.service.ADRDrugReactionPositiveResultService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 药品-不良反应关联统计定时任务配置类
 */
@Component
public class ADRStatisticsScheduler {

    private static final Logger logger = LoggerFactory.getLogger(ADRStatisticsScheduler.class);

    @Autowired
    private ADRDrugReactionStatisticsService statisticsService;
    
    @Autowired
    private ADRService adrService;
    
    @Autowired
    private ADRDrugReactionPositiveResultService positiveResultService;

    /**
     * 定时执行药品-不良反应关联统计
     * 每天北京时间17:48执行一次
     * cron表达式: 秒 分 时 日 月 周 年
     * 0 48 17 ? * * 表示每天17:48执行
     * 通过zone参数明确指定使用北京时间（Asia/Shanghai）
     */
    @Scheduled(cron = "0 42 15 ? * * ", zone = "Asia/Shanghai")
    public void scheduleStatistics() {
        logger.info("开始执行药品-不良反应关联统计...");
        try {
            statisticsService.executeStatistics();
            logger.info("药品-不良反应关联统计执行成功");
        } catch (Exception e) {
            logger.error("药品-不良反应关联统计执行失败: {}", e.getMessage(), e);
        }
    }

    /*
      测试用的定时任务，每分钟执行一次
      用于开发调试，可以随时注释或删除
     */
    // @Scheduled(cron = "0 * * * * ?")
    // public void testSchedule() {
    //     logger.info("测试定时任务执行...");
    //     try {
    //         statisticsService.executeStatistics();
    //         logger.info("测试定时任务执行成功");
    //     } catch (Exception e) {
    //         logger.error("测试定时任务执行失败: {}", e.getMessage(), e);
    //     }
    // }
    
    /**
     * 定时执行月度不良反应统计
     * 每月1日北京时间凌晨2点执行一次
     * cron表达式: 秒 分 时 日 月 周 年
     * 0 0 2 1 * ? 表示每月1日2点执行
     */
    @Scheduled(cron = "0 30 15 ? * * ", zone = "Asia/Shanghai")
    public void scheduleMonthlyStatistics() {
        logger.info("开始执行月度不良反应统计...");
        try {
            adrService.generateMonthlyStatistics();
            logger.info("月度不良反应统计执行成功");
        } catch (Exception e) {
            logger.error("月度不良反应统计执行失败: {}", e.getMessage(), e);
        }
    }
    
    /**
     * 定时执行药品-不良反应阳性判定
     * 在药品-不良反应关联统计之后执行（每天14:30）
     * cron表达式: 秒 分 时 日 月 周 年
     * 0 30 14 ? * * 表示每天14:30执行
     */
    @Scheduled(cron = "0 00 13 ? * * ", zone = "Asia/Shanghai")
    public void schedulePositiveDecision() {
        logger.info("开始执行药品-不良反应阳性判定...");
        try {
            positiveResultService.executePositiveDecision();
            logger.info("药品-不良反应阳性判定执行成功");
        } catch (Exception e) {
            logger.error("药品-不良反应阳性判定执行失败: {}", e.getMessage(), e);
        }
    }
}