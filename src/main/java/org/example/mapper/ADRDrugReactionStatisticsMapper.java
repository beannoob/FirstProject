package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.entity.ADR.ADRDrugReactionStatistics;

import java.util.List;

/**
 * 药品-不良反应关联统计Mapper接口
 */
@Mapper
public interface ADRDrugReactionStatisticsMapper {
    
    /**
     * 查询所有药品-不良反应关联统计数据
     */
    List<ADRDrugReactionStatistics> findAll();
    
    /**
     * 根据药品名称查询统计数据
     */
    List<ADRDrugReactionStatistics> findByMedicineName(String medicineName);
    
    /**
     * 根据不良反应名称查询统计数据
     */
    List<ADRDrugReactionStatistics> findByReactionName(String reactionName);
    
    /**
     * 清空统计表
     */
    void truncateTable();
    
    /**
     * 使用SQL直接生成药品-不良反应关联统计数据
     * 这个方法会直接在数据库层面完成所有统计计算
     */
    void generateStatisticsBySql();
    
    /**
     * 查询排名前5的药品-不良反应关联统计数据
     */
    List<ADRDrugReactionStatistics> findTop5ByTotalCountDesc();
}