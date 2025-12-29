package org.example.mapper;

import org.example.entity.ADR.ADRDrugReactionPositiveResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 药品-不良反应阳性判定结果Mapper接口
 */
@Mapper
public interface ADRDrugReactionPositiveResultMapper {
    
    /**
     * 清空阳性判定结果表
     */
    void truncateTable();
    
    /**
     * 批量插入阳性判定结果
     * @param results 阳性判定结果列表
     */
    void batchInsert(@Param("results") List<ADRDrugReactionPositiveResult> results);
    
    /**
     * 根据药品名称和不良反应名称查询阳性判定结果
     * @param drugName 药品名称
     * @param reactionName 不良反应名称
     * @return 阳性判定结果
     */
    ADRDrugReactionPositiveResult selectByDrugAndReaction(
            @Param("drugName") String drugName,
            @Param("reactionName") String reactionName);
    
    /**
     * 根据药品名称查询阳性判定结果
     * @param drugName 药品名称
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> selectByDrugName(@Param("drugName") String drugName);
    
    /**
     * 根据不良反应名称查询阳性判定结果
     * @param reactionName 不良反应名称
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> selectByReactionName(@Param("reactionName") String reactionName);
    
    /**
     * 查询所有阳性判定结果
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> selectAll();
    
    /**
     * 查询所有阳性结果（isPositive = true）
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> selectPositiveResults();
    
    /**
     * 根据算法类型查询阳性判定结果
     * @param algorithmType 算法类型
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> selectByAlgorithmType(
            @Param("algorithmType") String algorithmType);
    
    /**
     * 根据阳性得分范围查询结果
     * @param minScore 最小得分
     * @param maxScore 最大得分
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> selectByScoreRange(
            @Param("minScore") Double minScore,
            @Param("maxScore") Double maxScore);
    
    /**
     * 更新阳性判定结果
     * @param result 阳性判定结果
     */
    void update(ADRDrugReactionPositiveResult result);
    
    /**
     * 根据药品名称删除结果
     * @param drugName 药品名称
     */
    void deleteByDrugName(@Param("drugName") String drugName);
    
    /**
     * 根据不良反应名称删除结果
     * @param reactionName 不良反应名称
     */
    void deleteByReactionName(@Param("reactionName") String reactionName);
    
    /**
     * 分页查询阳性判定结果
     * @param offset 偏移量
     * @param limit 限制数量
     * @param keyword 关键词（药品名称或不良反应名称）
     * @param sortField 排序字段
     * @param sortOrder 排序方向（ASC或DESC）
     * @return 阳性判定结果列表
     */
    List<ADRDrugReactionPositiveResult> selectPage(@Param("offset") int offset, 
                                                  @Param("limit") int limit,
                                                  @Param("keyword") String keyword,
                                                  @Param("sortField") String sortField,
                                                  @Param("sortOrder") String sortOrder);
    
    /**
     * 统计符合条件的阳性判定结果总数
     * @param keyword 关键词（药品名称或不良反应名称）
     * @return 符合条件的记录总数
     */
    long count(@Param("keyword") String keyword);
}
