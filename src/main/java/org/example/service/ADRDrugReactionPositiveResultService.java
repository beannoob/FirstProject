package org.example.service;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.ADR.ADRDrugReactionPositiveResult;
import java.util.List;
import java.util.Map;

/**
 * 药品-不良反应阳性判定结果服务接口
 */
public interface ADRDrugReactionPositiveResultService {
    
    /**
     * 执行阳性判定（基于统计显著性）
     */
    void executePositiveDecision();
    
    /**
     * 执行阳性判定（支持统计显著性和机器学习两种方式）
     * @param useMachineLearning 是否使用机器学习模式
     */
    void executePositiveDecision(boolean useMachineLearning);
    
    /**
     * 获取所有阳性判定结果
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> getAllResults();
    
    /**
     * 获取所有阳性结果（isPositive = true）
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> getPositiveResults();
    
    /**
     * 根据药品名称和不良反应名称查询阳性判定结果
     * @param drugName 药品名称
     * @param reactionName 不良反应名称
     * @return 阳性判定结果
     */
    ADRDrugReactionPositiveResult getResultByDrugAndReaction(String drugName, String reactionName);
    
    /**
     * 根据药品名称查询阳性判定结果
     * @param drugName 药品名称
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> getByDrugName(String drugName);
    
    /**
     * 根据不良反应名称查询阳性判定结果
     * @param reactionName 不良反应名称
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> getByReactionName(String reactionName);
    
    /**
     * 根据算法类型查询阳性判定结果
     * @param algorithmType 算法类型
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> getResultsByAlgorithmType(String algorithmType);
    
    /**
     * 根据算法类型查询阳性判定结果（别名，为了兼容控制器）
     * @param algorithmType 算法类型
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> getByAlgorithmType(String algorithmType);
    
    /**
     * 根据阳性得分范围查询结果
     * @param minScore 最小得分
     * @param maxScore 最大得分
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> getResultsByScoreRange(double minScore, double maxScore);
    
    /**
     * 根据阳性得分范围查询结果（别名，为了兼容控制器）
     * @param minScore 最小得分
     * @param maxScore 最大得分
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> getByScoreRange(double minScore, double maxScore);
    
    /**
     * 获取阳性判定结果的摘要信息
     * @return 摘要信息Map
     */
    Map<String, Object> getResultsSummary();
    
    /**
     * 获取阳性判定结果的摘要信息（别名，为了兼容控制器）
     * @return 摘要信息Map
     */
    Map<String, Object> getSummary();
    
    /**
     * 获取排名前N的阳性结果
     * @param topN 前N个结果
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> getTopPositiveResults(int topN);
    
    /**
     * 手动添加阳性判定结果
     * @param result 阳性判定结果
     */
    void addResult(ADRDrugReactionPositiveResult result);
    
    /**
     * 批量添加阳性判定结果
     * @param results 阳性判定结果列表
     */
    void addResultsBatch(List<ADRDrugReactionPositiveResult> results);
    
    /**
     * 更新阳性判定结果
     * @param result 阳性判定结果
     */
    void updateResult(ADRDrugReactionPositiveResult result);
    
    /**
     * 删除阳性判定结果
     * @param drugName 药品名称
     * @param reactionName 不良反应名称
     */
    void deleteResult(String drugName, String reactionName);
    
    /**
     * 清空阳性判定结果表
     */
    void clearAllResults();
    
    /**
     * 清空阳性判定结果表（别名，为了兼容控制器）
     */
    void clearResults();
    
    /**
     * 根据药品名称和不良反应名称删除记录（别名，为了兼容控制器）
     * @param drugName 药品名称
     * @param reactionName 不良反应名称
     */
    void deleteByDrugAndReaction(String drugName, String reactionName);
    
    /**
     * 获取Top 5阳性判定结果（为了兼容控制器）
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> getTop5Results();
    
    /**
     * 分页查询阳性判定结果
     * @param pageRequest 分页请求参数
     * @return 分页查询结果
     */
    PageResult<ADRDrugReactionPositiveResult> findPage(PageRequest pageRequest);
}
