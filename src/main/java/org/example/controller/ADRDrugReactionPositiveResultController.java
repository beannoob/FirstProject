package org.example.controller;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.ADR.ADRDrugReactionPositiveResult;
import org.example.response.Result;
import org.example.service.ADRDrugReactionPositiveResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 药品-不良反应阳性判定结果控制器
 * 提供阳性判定结果的RESTful API接口
 */
@RestController
@RequestMapping("/api/adr-positive")
@CrossOrigin
public class ADRDrugReactionPositiveResultController {

    @Autowired
    private ADRDrugReactionPositiveResultService positiveResultService;

    // ==================== 查询相关接口 ====================

    /**
     * 查询所有阳性判定结果
     */
    @GetMapping("/all")
    public ResponseEntity<List<ADRDrugReactionPositiveResult>> getAll() {
        List<ADRDrugReactionPositiveResult> list = positiveResultService.getAllResults();
        return ResponseEntity.ok(list);
    }

    /**
     * 查询阳性结果（仅返回阳性判定的记录）
     */
    @GetMapping("/positive")
    public ResponseEntity<List<ADRDrugReactionPositiveResult>> getPositiveResults() {
        List<ADRDrugReactionPositiveResult> list = positiveResultService.getPositiveResults();
        return ResponseEntity.ok(list);
    }

    /**
     * 根据药品名称查询阳性判定结果
     */
    @GetMapping("/drug/{drugName}")
    public ResponseEntity<List<ADRDrugReactionPositiveResult>> getByDrugName(@PathVariable String drugName) {
        List<ADRDrugReactionPositiveResult> list = positiveResultService.getByDrugName(drugName);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据不良反应名称查询阳性判定结果
     */
    @GetMapping("/reaction/{reactionName}")
    public ResponseEntity<List<ADRDrugReactionPositiveResult>> getByReactionName(@PathVariable String reactionName) {
        List<ADRDrugReactionPositiveResult> list = positiveResultService.getByReactionName(reactionName);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据算法类型查询阳性判定结果
     */
    @GetMapping("/algorithm/{algorithmType}")
    public ResponseEntity<List<ADRDrugReactionPositiveResult>> getByAlgorithmType(@PathVariable String algorithmType) {
        List<ADRDrugReactionPositiveResult> list = positiveResultService.getByAlgorithmType(algorithmType);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据得分范围查询阳性判定结果
     */
    @GetMapping("/score-range")
    public ResponseEntity<List<ADRDrugReactionPositiveResult>> getByScoreRange(
            @RequestParam double minScore, @RequestParam double maxScore) {
        List<ADRDrugReactionPositiveResult> list = positiveResultService.getByScoreRange(minScore, maxScore);
        return ResponseEntity.ok(list);
    }

    // ==================== 执行判定接口 ====================

    /**
     * 手动触发药品-不良反应阳性判定
     * @param useMachineLearning 是否使用机器学习模式（可选，默认为false）
     */
    @PostMapping("/execute")
    public ResponseEntity<?> executePositiveDecision(@RequestParam(required = false, defaultValue = "false") boolean useMachineLearning) {
        // 直接调用支持机器学习的判定方法
        positiveResultService.executePositiveDecision(useMachineLearning);
        return ResponseEntity.ok().build();
    }

    // ==================== 管理相关接口 ====================

    /**
     * 清空阳性判定结果表
     */
    @DeleteMapping("/truncate")
    public ResponseEntity<?> truncateTable() {
        positiveResultService.clearResults();
        return ResponseEntity.ok().build();
    }

    /**
     * 根据药品名称和不良反应名称删除记录
     */
    @DeleteMapping("/drug-reaction/{drugName}/{reactionName}")
    public ResponseEntity<?> deleteByDrugAndReaction(
            @PathVariable String drugName, @PathVariable String reactionName) {
        positiveResultService.deleteByDrugAndReaction(drugName, reactionName);
        return ResponseEntity.ok().build();
    }

    // ==================== 统计摘要接口 ====================

    /**
     * 获取阳性判定结果的统计摘要
     */
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getSummary() {
        Map<String, Object> summary = positiveResultService.getSummary();
        return ResponseEntity.ok(summary);
    }

    /**
     * 获取Top 5阳性判定结果
     */
    @GetMapping("/top5")
    public ResponseEntity<List<ADRDrugReactionPositiveResult>> getTop5Results() {
        List<ADRDrugReactionPositiveResult> list = positiveResultService.getTop5Results();
        return ResponseEntity.ok(list);
    }
    
    /**
     * 分页查询阳性判定结果
     */
    @GetMapping("/page")
    public ResponseEntity<Result<PageResult<ADRDrugReactionPositiveResult>>> findPage(
            @RequestParam(defaultValue = "1") Integer page, 
            @RequestParam(defaultValue = "10") Integer pageSize, 
            @RequestParam(required = false) String keyword, 
            @RequestParam(required = false) String sortField, 
            @RequestParam(required = false, defaultValue = "asc") String sortOrder) {
        try {
            // 构建分页请求
            PageRequest pageRequest = new PageRequest();
            pageRequest.setPage(page);
            pageRequest.setPageSize(pageSize);
            pageRequest.setKeyword(keyword);
            pageRequest.setSortField(sortField);
            pageRequest.setSortOrder(sortOrder);
            
            // 调用服务层进行分页查询
            PageResult<ADRDrugReactionPositiveResult> pageResult = positiveResultService.findPage(pageRequest);
            
            // 返回成功结果
            return ResponseEntity.ok(Result.success(pageResult));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(Result.error("分页查询失败：" + e.getMessage()));
        }
    }
}