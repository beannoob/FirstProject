package org.example.service;

import org.example.entity.ADR.ADR;
import org.example.entity.ADR.ADRDrugRecord;
import org.example.entity.ADR.ADRDrugReactionStatistics;
import org.example.entity.ADR.ADRReaction;
import org.example.mapper.ADRDrugReactionStatisticsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 药品-不良反应关联统计服务类
 */
@Service
public class ADRDrugReactionStatisticsService {

    @Autowired
    private ADRDrugReactionStatisticsMapper statisticsMapper;

    @Autowired
    private ADRService adrService;

    @Autowired
    private ADRDrugRecordService adrDrugRecordService;

    @Autowired
    private ADRReactionService adrReactionService;

    /**
     * 执行药品-不良反应关联统计（带进度显示）
     */
    @Transactional
    public void executeStatistics() {
        System.out.println("=== 开始执行药品-不良反应关联统计 ===");
        long startTime = System.currentTimeMillis();
        
        // 1. 先清空现有统计表
        System.out.println("1. 清空现有统计表...");
        statisticsMapper.truncateTable();
        System.out.println("   ✓ 统计表清空完成");
        
        // 2. 使用SQL直接在数据库层面完成所有统计计算（更高效）
        System.out.println("2. 开始执行数据库层面统计计算...");
        statisticsMapper.generateStatisticsBySql();
        System.out.println("   ✓ 数据库统计计算完成");
        
        // 3. 统计完成
        long endTime = System.currentTimeMillis();
        long totalTime = (endTime - startTime) / 1000;
        
        // 4. 打印统计结果摘要
        Map<String, Object> summary = getStatisticsSummary();
        System.out.println("3. 统计结果摘要：");
        System.out.println("   - 总组合数: " + summary.get("totalPairs"));
        System.out.println("   - 总出现次数: " + summary.get("totalOccurrences"));
        
        System.out.printf("=== 统计任务执行完成，总耗时: %ds ===\n", totalTime);
    }

    /**
     * 获取所有药品-不良反应关联统计数据
     */
    public List<ADRDrugReactionStatistics> getAllStatistics() {
        return statisticsMapper.findAll();
    }

    /**
     * 根据药品名称查询统计数据
     */
    public List<ADRDrugReactionStatistics> getStatisticsByMedicineName(String medicineName) {
        return statisticsMapper.findByMedicineName(medicineName);
    }

    /**
     * 根据不良反应名称查询统计数据
     */
    public List<ADRDrugReactionStatistics> getStatisticsByReactionName(String reactionName) {
        return statisticsMapper.findByReactionName(reactionName);
    }

    /**
     * 获取统计数据的摘要信息
     */
    public Map<String, Object> getStatisticsSummary() {
        List<ADRDrugReactionStatistics> allStats = getAllStatistics();
        
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalPairs", allStats.size());
        
        // 计算总出现次数
        int totalOccurrences = allStats.stream()
                .mapToInt(ADRDrugReactionStatistics::getTotalCount)
                .sum();
        summary.put("totalOccurrences", totalOccurrences);
        
        // 找出出现次数最多的前10对组合
        List<ADRDrugReactionStatistics> top10 = allStats.stream()
                .sorted(Comparator.comparingInt(ADRDrugReactionStatistics::getTotalCount).reversed())
                .limit(10)
                .collect(Collectors.toList());
        summary.put("top10Pairs", top10);
        
        return summary;
    }
    
    /**
     * 获取排名前5的药品-不良反应关联统计数据
     * @return 排名前5的统计数据列表
     */
    public List<ADRDrugReactionStatistics> getTop5Statistics() {
        return statisticsMapper.findTop5ByTotalCountDesc();
    }
}