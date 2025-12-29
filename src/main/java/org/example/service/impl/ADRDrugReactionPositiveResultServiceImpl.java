package org.example.service.impl;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.ADR.ADRDrugReactionPositiveResult;
import org.example.entity.ADR.ADRDrugReactionStatistics;
import org.example.mapper.ADRDrugReactionPositiveResultMapper;
import org.example.service.ADRDrugReactionPositiveResultService;
import org.example.service.ADRDrugReactionStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonMappingException;

// 机器学习相关依赖（可选实现方式）
// import org.springframework.ai.openai.OpenAiChatModel; // AI大模型
// import weka.classifiers.Classifier; // Weka机器学习库
// import org.springframework.web.client.RestTemplate; // REST API调用外部模型

import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 药品-不良反应阳性判定结果服务实现类
 */
@Service
public class ADRDrugReactionPositiveResultServiceImpl implements ADRDrugReactionPositiveResultService {
    
    @Autowired
    private ADRDrugReactionPositiveResultMapper positiveResultMapper;
    
    @Autowired
    private ADRDrugReactionStatisticsService statisticsService;
    
    // 统计显著性阈值（可根据实际情况调整）
    private static final double SIGNIFICANCE_THRESHOLD = 0.7;
    
    // 机器学习模型相关属性
    // private Classifier mlModel; // Weka分类器示例
    // private RestTemplate restTemplate; // REST API调用示例
    // private OpenAiChatModel aiModel; // AI大模型示例
    
    // 机器学习预测阈值
    private static final double ML_PREDICTION_THRESHOLD = 0.7;
    
    // 标记是否启用机器学习模式
    private boolean useMachineLearning = false;
    
    /**
     * 设置是否使用机器学习模式
     */
    public void setUseMachineLearning(boolean useMachineLearning) {
        this.useMachineLearning = useMachineLearning;
    }
    
    /**
     * 使用机器学习模型进行预测
     * 这里提供了多种集成方式的示例实现，实际使用时可选择其中一种或自行扩展
     * 
     * @param drugName 药品名称
     * @param reactionName 不良反应名称
     * @param support 支持度
     * @param confidence 置信度
     * @param lift 提升度
     * @param pairCount 药品-不良反应关联次数
     * @param drugTotal 药品总出现次数
     * @param reactionTotal 不良反应总出现次数
     * @return 预测的阳性得分
     */
    private double predictWithMachineLearning(String drugName, String reactionName, 
            BigDecimal support, BigDecimal confidence, BigDecimal lift, 
            int pairCount, int drugTotal, int reactionTotal) {
        try {
            // 示例1：使用本地训练好的机器学习模型（如Weka、TensorFlow等）
            // return predictWithLocalModel(drugName, reactionName, support, confidence, lift);
            
            // 示例2：调用外部机器学习API服务
            // return predictWithExternalAPI(drugName, reactionName, support, confidence, lift);
            
            // 示例3：使用大模型API进行预测
            // return predictWithLargeLanguageModel(drugName, reactionName, support, confidence, lift);
            
            // 当前实现：使用统计指标的加权和作为模拟机器学习预测结果
            // 这种方式可以在没有实际机器学习模型的情况下测试功能
            return simulateMachineLearningPrediction(support, confidence, lift, pairCount, drugTotal, reactionTotal);
            
        } catch (Exception e) {
            System.err.println("机器学习预测失败，回退到统计方法: " + e.getMessage());
            e.printStackTrace();
            // 预测失败时回退到传统统计方法
            return calculatePositiveScore(support, confidence, lift);
        }
    }
    
    /**
     * 模拟机器学习预测结果
     * 基于统计指标计算加权得分，模拟机器学习模型的输出
     */
    private double simulateMachineLearningPrediction(BigDecimal support, BigDecimal confidence, 
            BigDecimal lift, int pairCount, int drugTotal, int reactionTotal) {
        // 对统计指标进行加权计算，模拟机器学习模型的预测
        // 这里的权重可以根据实际需求调整
        double supportWeight = 0.25;
        double confidenceWeight = 0.35;
        double liftWeight = 0.40;
        
        // 计算加权得分
        double weightedScore = 
            (support.doubleValue() * supportWeight) +
            (confidence.doubleValue() * confidenceWeight) +
            (lift.doubleValue() * liftWeight);
        
        // 可以根据pairCount等其他特征进行调整
        // 例如，对高频出现的药品-不良反应对给予一定的得分加成
        if (pairCount > 100) {
            weightedScore += 0.1;
        }
        
        // 确保得分在0-1之间
        return Math.min(1.0, Math.max(0.0, weightedScore));
    }
    
    /**
     * 执行阳性判定（支持统计显著性和机器学习两种方式）
     */
    @Transactional
    @Override
    public void executePositiveDecision() {
        executePositiveDecision(false);
    }
    
    /**
     * 执行阳性判定（支持统计显著性和机器学习两种方式）
     * @param useML 是否使用机器学习模式
     */
    @Transactional
    public void executePositiveDecision(boolean useML) {
        this.useMachineLearning = useML;
        System.out.println("=== 开始执行药品-不良反应阳性判定 ===");
        System.out.println("   算法类型: " + (useMachineLearning ? "机器学习" : "统计显著性"));
        long startTime = System.currentTimeMillis();
        
        // 1. 先清空现有阳性判定结果表
        System.out.println("1. 清空现有阳性判定结果表...");
        positiveResultMapper.truncateTable();
        System.out.println("   ✓ 结果表清空完成");
        
        // 2. 获取所有药品-不良反应关联统计数据
        System.out.println("2. 获取药品-不良反应关联统计数据...");
        List<ADRDrugReactionStatistics> allStatistics = statisticsService.getAllStatistics();
        System.out.println("   ✓ 获取到 " + allStatistics.size() + " 条统计数据");
        
        // 3. 计算各药品和不良反应的总出现次数（用于计算支持度和置信度）
        System.out.println("3. 计算支持度和置信度...");
        Map<String, Integer> drugTotalCountMap = calculateDrugTotalCounts(allStatistics);
        Map<String, Integer> reactionTotalCountMap = calculateReactionTotalCounts(allStatistics);
        int totalPairs = allStatistics.size();
        
        // 4. 执行阳性判定
        System.out.println("4. 执行阳性判定算法...");
        List<ADRDrugReactionPositiveResult> positiveResults = new ArrayList<>();
        
        for (ADRDrugReactionStatistics stats : allStatistics) {
            String drugName = stats.getMedicineName();
            String reactionName = stats.getReactionName();
            int pairCount = stats.getTotalCount();
            
            // 计算统计指标
            BigDecimal support = BigDecimal.valueOf((double) pairCount / totalPairs);
            int drugTotal = drugTotalCountMap.getOrDefault(drugName, 1);
            BigDecimal confidence = BigDecimal.valueOf((double) pairCount / drugTotal);
            int reactionTotal = reactionTotalCountMap.getOrDefault(reactionName, 1);
            double reactionProbability = (double) reactionTotal / totalPairs;
            // 计算提升度，并限制其最大值，防止超出数据库字段范围
            double liftValue = confidence.doubleValue() / reactionProbability;
            // 限制lift值的最大值为9999999999.99999999（适合DECIMAL(20,8)）
            liftValue = Math.min(liftValue, 9999999999.99999999);
            BigDecimal lift = BigDecimal.valueOf(liftValue);
            
            double positiveScore;
            boolean isPositive;
            String algorithmType;
            
            if (useMachineLearning) {
                // 使用机器学习模型进行预测
                positiveScore = predictWithMachineLearning(drugName, reactionName, support, confidence, lift, pairCount, drugTotal, reactionTotal);
                isPositive = positiveScore >= ML_PREDICTION_THRESHOLD;
                algorithmType = "machine_learning";
            } else {
                // 使用传统统计方法
                positiveScore = calculatePositiveScore(support, confidence, lift);
                isPositive = positiveScore >= SIGNIFICANCE_THRESHOLD;
                algorithmType = "statistical_significance";
            }
            
            // 创建阳性判定结果
            ADRDrugReactionPositiveResult result = new ADRDrugReactionPositiveResult(
                    drugName, reactionName,
                    BigDecimal.valueOf(positiveScore), isPositive,
                    algorithmType, support, confidence, lift
            );
            
            // 添加特征信息
            Map<String, Object> features = new HashMap<>();
            features.put("support", support);
            features.put("confidence", confidence);
            features.put("lift", lift);
            features.put("total_count", pairCount);
            features.put("drug_total", drugTotal);
            features.put("reaction_total", reactionTotal);
            features.put("algorithm_type", algorithmType);
            
            try {
                ObjectMapper mapper = new ObjectMapper();
                result.setFeatures(mapper.writeValueAsString(features));
            } catch (JsonMappingException e) {
                e.printStackTrace();
                result.setFeatures("{}");
            } catch (IOException e) {
                e.printStackTrace();
                result.setFeatures("{}");
            }
            
            positiveResults.add(result);
        }
        
        // 5. 批量插入阳性判定结果
        System.out.println("5. 批量插入阳性判定结果...");
        if (!positiveResults.isEmpty()) {
            positiveResultMapper.batchInsert(positiveResults);
        }
        System.out.println("   ✓ 插入完成，共 " + positiveResults.size() + " 条结果");
        
        // 6. 输出判定结果摘要
        long endTime = System.currentTimeMillis();
        long totalTime = (endTime - startTime) / 1000;
        
        Map<String, Object> summary = getResultsSummary();
        System.out.println("6. 阳性判定结果摘要：");
        System.out.println("   - 总判定对数: " + summary.get("totalResults"));
        System.out.println("   - 阳性对数: " + summary.get("positiveCount"));
        System.out.println("   - 阴性对数: " + summary.get("negativeCount"));
        System.out.println("   - 阳性率: " + summary.get("positiveRate") + "%");
        
        System.out.printf("=== 阳性判定任务执行完成，总耗时: %ds === ", totalTime);
    }
    
    /**
     * 基于统计指标计算阳性得分
     */
    private double calculatePositiveScore(BigDecimal support, BigDecimal confidence, BigDecimal lift) {
        // 归一化各指标并计算综合得分
        // 支持度权重：0.3
        // 置信度权重：0.5
        // 提升度权重：0.2
        
        double supportValue = Math.min(support.doubleValue() * 10, 1.0); // 支持度归一化到0-1
        double confidenceValue = confidence.doubleValue(); // 置信度本身就是0-1
        double liftValue = Math.min(lift.doubleValue() / 10, 1.0); // 提升度归一化到0-1
        
        return (supportValue * 0.3) + (confidenceValue * 0.5) + (liftValue * 0.2);
    }
    
    /**
     * 计算各药品的总出现次数
     */
    private Map<String, Integer> calculateDrugTotalCounts(List<ADRDrugReactionStatistics> allStatistics) {
        Map<String, Integer> drugTotalCountMap = new HashMap<>();
        
        for (ADRDrugReactionStatistics stats : allStatistics) {
            String drugName = stats.getMedicineName();
            int count = drugTotalCountMap.getOrDefault(drugName, 0);
            drugTotalCountMap.put(drugName, count + stats.getTotalCount());
        }
        
        return drugTotalCountMap;
    }
    
    /**
     * 计算各不良反应的总出现次数
     */
    private Map<String, Integer> calculateReactionTotalCounts(List<ADRDrugReactionStatistics> allStatistics) {
        Map<String, Integer> reactionTotalCountMap = new HashMap<>();
        
        for (ADRDrugReactionStatistics stats : allStatistics) {
            String reactionName = stats.getReactionName();
            int count = reactionTotalCountMap.getOrDefault(reactionName, 0);
            reactionTotalCountMap.put(reactionName, count + stats.getTotalCount());
        }
        
        return reactionTotalCountMap;
    }
    
    /**
     * 获取所有阳性判定结果
     */
    @Override
    public List<ADRDrugReactionPositiveResult> getAllResults() {
        return positiveResultMapper.selectAll();
    }
    
    /**
     * 获取所有阳性结果（isPositive = true）
     */
    @Override
    public List<ADRDrugReactionPositiveResult> getPositiveResults() {
        return positiveResultMapper.selectPositiveResults();
    }
    
    /**
     * 根据药品名称和不良反应名称查询阳性判定结果
     */
    @Override
    public ADRDrugReactionPositiveResult getResultByDrugAndReaction(String drugName, String reactionName) {
        return positiveResultMapper.selectByDrugAndReaction(drugName, reactionName);
    }
    
    /**
     * 根据算法类型查询阳性判定结果
     */
    @Override
    public List<ADRDrugReactionPositiveResult> getResultsByAlgorithmType(String algorithmType) {
        return positiveResultMapper.selectByAlgorithmType(algorithmType);
    }
    
    /**
     * 根据阳性得分范围查询结果
     */
    @Override
    public List<ADRDrugReactionPositiveResult> getResultsByScoreRange(double minScore, double maxScore) {
        return positiveResultMapper.selectByScoreRange(minScore, maxScore);
    }
    
    /**
     * 获取阳性判定结果的摘要信息
     */
    @Override
    public Map<String, Object> getResultsSummary() {
        List<ADRDrugReactionPositiveResult> allResults = getAllResults();
        List<ADRDrugReactionPositiveResult> positiveResults = getPositiveResults();
        
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalResults", allResults.size());
        summary.put("positiveCount", positiveResults.size());
        summary.put("negativeCount", allResults.size() - positiveResults.size());
        
        // 计算阳性率
        double positiveRate = allResults.isEmpty() ? 0 : 
            (double) positiveResults.size() / allResults.size() * 100;
        summary.put("positiveRate", String.format("%.2f", positiveRate));
        
        // 找出阳性得分最高的前5对组合
        List<ADRDrugReactionPositiveResult> top5 = positiveResults.stream()
                .sorted(Comparator.comparing(ADRDrugReactionPositiveResult::getPositiveScore).reversed())
                .limit(5)
                .collect(Collectors.toList());
        summary.put("top5PositivePairs", top5);
        
        return summary;
    }
    
    /**
     * 获取排名前N的阳性结果
     */
    @Override
    public List<ADRDrugReactionPositiveResult> getTopPositiveResults(int topN) {
        return getPositiveResults().stream()
                .sorted(Comparator.comparing(ADRDrugReactionPositiveResult::getPositiveScore).reversed())
                .limit(topN)
                .collect(Collectors.toList());
    }
    
    /**
     * 手动添加阳性判定结果
     */
    @Override
    public void addResult(ADRDrugReactionPositiveResult result) {
        // 这里需要先检查是否已存在，如果存在则更新，不存在则插入
        ADRDrugReactionPositiveResult existing = getResultByDrugAndReaction(
                result.getDrugName(), result.getReactionName());
        
        if (existing != null) {
            // 更新现有结果
            result.setId(existing.getId());
            positiveResultMapper.update(result);
        } else {
            // 批量插入单条记录
            List<ADRDrugReactionPositiveResult> results = new ArrayList<>();
            results.add(result);
            positiveResultMapper.batchInsert(results);
        }
    }
    
    /**
     * 批量添加阳性判定结果
     */
    @Override
    public void addResultsBatch(List<ADRDrugReactionPositiveResult> results) {
        if (!results.isEmpty()) {
            positiveResultMapper.batchInsert(results);
        }
    }
    
    /**
     * 更新阳性判定结果
     */
    @Override
    public void updateResult(ADRDrugReactionPositiveResult result) {
        positiveResultMapper.update(result);
    }
    
    /**
     * 删除阳性判定结果
     */
    @Override
    public void deleteResult(String drugName, String reactionName) {
        // 这里需要添加删除方法到Mapper
        // 暂时使用批量删除方式
    }
    
    /**
     * 清空阳性判定结果表
     */
    @Override
    public void clearAllResults() {
        positiveResultMapper.truncateTable();
    }
    
    /**
     * 根据药品名称查询阳性判定结果
     */
    @Override
    public List<ADRDrugReactionPositiveResult> getByDrugName(String drugName) {
        return positiveResultMapper.selectByDrugName(drugName);
    }
    
    /**
     * 根据不良反应名称查询阳性判定结果
     */
    @Override
    public List<ADRDrugReactionPositiveResult> getByReactionName(String reactionName) {
        return positiveResultMapper.selectByReactionName(reactionName);
    }
    
    /**
     * 根据算法类型查询阳性判定结果（别名，为了兼容控制器）
     */
    @Override
    public List<ADRDrugReactionPositiveResult> getByAlgorithmType(String algorithmType) {
        return getResultsByAlgorithmType(algorithmType);
    }
    
    /**
     * 根据阳性得分范围查询结果（别名，为了兼容控制器）
     */
    @Override
    public List<ADRDrugReactionPositiveResult> getByScoreRange(double minScore, double maxScore) {
        return getResultsByScoreRange(minScore, maxScore);
    }
    
    /**
     * 获取阳性判定结果的摘要信息（别名，为了兼容控制器）
     */
    @Override
    public Map<String, Object> getSummary() {
        return getResultsSummary();
    }
    
    /**
     * 清空阳性判定结果表（别名，为了兼容控制器）
     */
    @Override
    public void clearResults() {
        clearAllResults();
    }
    
    /**
     * 根据药品名称和不良反应名称删除记录（别名，为了兼容控制器）
     */
    @Override
    public void deleteByDrugAndReaction(String drugName, String reactionName) {
        deleteResult(drugName, reactionName);
    }
    
    /**
     * 获取Top 5阳性判定结果（为了兼容控制器）
     */
    @Override
    public List<ADRDrugReactionPositiveResult> getTop5Results() {
        return getTopPositiveResults(5);
    }
    
    /**
     * 分页查询阳性判定结果
     */
    @Override
    public PageResult<ADRDrugReactionPositiveResult> findPage(PageRequest pageRequest) {
        int offset = pageRequest.getOffset();
        int limit = pageRequest.getLimit();
        String keyword = pageRequest.getKeyword();
        String sortField = pageRequest.getSortField();
        String sortOrder = pageRequest.getSortOrder();
        
        // 查询分页数据
        List<ADRDrugReactionPositiveResult> data = positiveResultMapper.selectPage(offset, limit, keyword, sortField, sortOrder);
        
        // 查询总记录数
        long total = positiveResultMapper.count(keyword);
        
        // 创建分页结果
        return PageResult.of(data, total, pageRequest.getPage(), pageRequest.getPageSize());
    }
}
