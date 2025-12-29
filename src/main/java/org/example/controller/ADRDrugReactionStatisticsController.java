package org.example.controller;

import org.example.entity.ADR.ADRDrugReactionStatistics;
import org.example.service.ADRDrugReactionStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 药品-不良反应关联统计控制器
 */
@RestController
@RequestMapping("/api/adr-drug-reaction-statistics")
public class ADRDrugReactionStatisticsController {

    @Autowired
    private ADRDrugReactionStatisticsService statisticsService;

    /**
     * 手动触发统计执行
     */
    @PostMapping("/execute")
    public ResponseEntity<String> executeStatistics() {
        try {
            statisticsService.executeStatistics();
            return new ResponseEntity<>("统计执行成功", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("统计执行失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 获取所有统计数据
     */
    @GetMapping
    public ResponseEntity<List<ADRDrugReactionStatistics>> getAllStatistics() {
        try {
            List<ADRDrugReactionStatistics> statistics = statisticsService.getAllStatistics();
            return new ResponseEntity<>(statistics, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 根据药品名称查询统计数据
     */
    @GetMapping("/by-drug")
    public ResponseEntity<List<ADRDrugReactionStatistics>> getStatisticsByDrugName(
            @RequestParam("drugName") String drugName) {
        try {
            List<ADRDrugReactionStatistics> statistics = statisticsService.getStatisticsByMedicineName(drugName);
            return new ResponseEntity<>(statistics, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 根据不良反应名称查询统计数据
     */
    @GetMapping("/by-reaction")
    public ResponseEntity<List<ADRDrugReactionStatistics>> getStatisticsByReactionName(
            @RequestParam("reactionName") String reactionName) {
        try {
            List<ADRDrugReactionStatistics> statistics = statisticsService.getStatisticsByReactionName(reactionName);
            return new ResponseEntity<>(statistics, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 获取统计数据摘要信息
     */
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getStatisticsSummary() {
        try {
            Map<String, Object> summary = statisticsService.getStatisticsSummary();
            return new ResponseEntity<>(summary, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 获取排名前5的药品-不良反应关联统计数据
     */
    @GetMapping("/top5")
    public ResponseEntity<List<ADRDrugReactionStatistics>> getTop5Statistics() {
        try {
            List<ADRDrugReactionStatistics> statistics = statisticsService.getTop5Statistics();
            return new ResponseEntity<>(statistics, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}