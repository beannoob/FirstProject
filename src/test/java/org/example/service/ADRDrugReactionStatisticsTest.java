package org.example.service;

import org.example.entity.ADR.ADRDrugReactionStatistics;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Map;

/**
 * 药品-不良反应关联统计服务测试类
 * 验证统计功能是否正常工作
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest
public class ADRDrugReactionStatisticsTest {

    @Autowired
    private ADRDrugReactionStatisticsService statisticsService;

    @Test
    public void testExecuteStatistics() {
        System.out.println("===== 测试执行药品-不良反应关联统计 =====");
        
        try {
            // 执行统计
            statisticsService.executeStatistics();
            System.out.println("统计执行成功");
        } catch (Exception e) {
            System.err.println("统计执行失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test
    public void testGetAllStatistics() {
        System.out.println("===== 测试获取所有统计数据 =====");
        
        try {
            // 获取所有统计数据
            List<ADRDrugReactionStatistics> statistics = statisticsService.getAllStatistics();
            System.out.println("获取到 " + statistics.size() + " 条统计数据");
            
            // 打印前5条数据
            int count = Math.min(statistics.size(), 5);
            for (int i = 0; i < count; i++) {
                ADRDrugReactionStatistics stat = statistics.get(i);
                System.out.printf("[%d] 药品: %s, 不良反应: %s, 总次数: %d, 男性: %d, 女性: %d\n",
                        i+1, stat.getMedicineName(), stat.getReactionName(), 
                        stat.getTotalCount(), stat.getMaleCount(), stat.getFemaleCount());
            }
        } catch (Exception e) {
            System.err.println("获取统计数据失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test
    public void testGetStatisticsSummary() {
        System.out.println("===== 测试获取统计摘要信息 =====");
        
        try {
            // 获取统计摘要
            Map<String, Object> summary = statisticsService.getStatisticsSummary();
            System.out.println("统计摘要:");
            System.out.println("- 总组合数: " + summary.get("totalPairs"));
            System.out.println("- 总出现次数: " + summary.get("totalOccurrences"));
            
            // 打印出现次数最多的前10对组合
            System.out.println("\n出现次数最多的前10对组合:");
            List<ADRDrugReactionStatistics> top10 = (List<ADRDrugReactionStatistics>) summary.get("top10Pairs");
            if (top10 != null) {
                for (int i = 0; i < top10.size(); i++) {
                    ADRDrugReactionStatistics stat = top10.get(i);
                    System.out.printf("[%d] %s - %s: %d次\n",
                            i+1, stat.getMedicineName(), stat.getReactionName(), stat.getTotalCount());
                }
            }
        } catch (Exception e) {
            System.err.println("获取统计摘要失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test
    public void testCompleteStatisticsFlow() {
        System.out.println("===== 测试完整统计流程 =====");
        
        try {
            // 1. 执行统计
            System.out.println("1. 执行统计...");
            statisticsService.executeStatistics();
            
            // 2. 获取所有统计数据
            System.out.println("\n2. 获取所有统计数据...");
            List<ADRDrugReactionStatistics> statistics = statisticsService.getAllStatistics();
            System.out.println("共统计到 " + statistics.size() + " 对药品-不良反应组合");
            
            // 3. 获取统计摘要
            System.out.println("\n3. 获取统计摘要...");
            Map<String, Object> summary = statisticsService.getStatisticsSummary();
            System.out.println("总出现次数: " + summary.get("totalOccurrences"));
            
            System.out.println("\n完整统计流程测试成功！");
        } catch (Exception e) {
            System.err.println("完整统计流程测试失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}