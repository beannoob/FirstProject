package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.entity.ADR.ADRDrugRecord;


import java.time.LocalDateTime;
import java.util.List;

/**
 * ADR用药记录 Mapper 接口
 * 定义ADR用药记录相关的数据库操作方法
 */
public interface ADRDrugRecordMapper {

    /**
     * 查询所有用药记录
     */
    List<ADRDrugRecord> findAll();

    /**
     * 根据主键ID查询用药记录
     */
    ADRDrugRecord findById(Long id);

    /**
     * 根据不良反应记录ID查询用药记录
     */
    List<ADRDrugRecord> findByAdrId(@Param("adrId") Long adrId);

    /**
     * 根据药品ID查询用药记录
     */
    List<ADRDrugRecord> findByMedicineId(@Param("medicineId") String medicineId);

    /**
     * 根据药品名称查询用药记录
     */
    List<ADRDrugRecord> findByMedicineName(@Param("medicineName") String medicineName);

    /**
     * 根据主要成分查询用药记录
     */
    List<ADRDrugRecord> findByActiveIngredient(@Param("activeIngredient") String activeIngredient);

    /**
     * 插入新的用药记录
     */
    int insert(ADRDrugRecord record);

    /**
     * 更新用药记录
     */
    int update(ADRDrugRecord record);

    /**
     * 根据主键ID删除用药记录
     */
    int deleteById(Long id);

    /**
     * 根据不良反应记录ID删除用药记录
     */
    int deleteByAdrId(@Param("adrId") Long adrId);

    /**
     * 根据药品ID删除用药记录
     */
    int deleteByMedicineId(@Param("medicineId") String medicineId);

    /**
     * 根据ID检查用药记录是否存在
     */
    boolean existsById(@Param("id") Long id);

    /**
     * 统计指定ADR记录中的用药记录数量
     */
    Long countByAdrId(@Param("adrId") Long adrId);

    /**
     * 统计指定药品的用药记录数量
     */
    Long countByMedicineId(@Param("medicineId") String medicineId);

    /**
     * 根据去激发反应类型查询用药记录
     */
    List<ADRDrugRecord> findByDechallenge(@Param("dechallenge") String dechallenge);

    /**
     * 根据再激发反应类型查询用药记录
     */
    List<ADRDrugRecord> findByRechallenge(@Param("rechallenge") String rechallenge);

    /**
     * 根据用药频率查询用药记录
     */
    List<ADRDrugRecord> findByFreq(@Param("freq") String freq);

    /**
     * 根据开始用药时间范围查询
     */
    List<ADRDrugRecord> findByBeginUseBetween(@Param("startDate") LocalDateTime startDate, 
                                              @Param("endDate") LocalDateTime endDate);

    /**
     * 根据最后用药时间范围查询
     */
    List<ADRDrugRecord> findByLastUseBetween(@Param("startDate") LocalDateTime startDate, 
                                             @Param("endDate") LocalDateTime endDate);

    /**
     * 根据不良反应记录ID查询用量最多的用药记录
     */
    List<ADRDrugRecord> findByAdrIdOrderByTotalDosageDesc(@Param("adrId") Long adrId);

    /**
     * 查找用药时间最长的用药记录
     */
    List<ADRDrugRecord> findByDurationDesc();

    /**
     * 查找正在用药的记录
     */
    List<ADRDrugRecord> findCurrentlyUsing();

    /**
     * 查找已停止用药的记录
     */
    List<ADRDrugRecord> findStoppedUsing();

    /**
     * 批量插入用药记录
     */
    int batchInsert(@Param("list") List<ADRDrugRecord> records);

    /**
     * 批量更新用药记录
     */
    int batchUpdate(@Param("records") List<ADRDrugRecord> records);

    /**
     * 根据时间范围批量删除用药记录
     */
    int deleteByTimeRange(@Param("startDate") LocalDateTime startDate, 
                          @Param("endDate") LocalDateTime endDate);

    /**
     * 清空所有用药记录（谨慎使用）
     */
    int truncateTable();

    /**
     * 查找最近添加的用药记录
     */
    List<ADRDrugRecord> findRecentRecords(int limit);

    /**
     * 根据不良反应记录ID和药品ID列表查询用药记录
     */
    List<ADRDrugRecord> findByAdrIdAndMedicineIds(@Param("adrId") Long adrId, 
                                                   @Param("medicineIds") List<String> medicineIds);

    /**
     * 根据不良反应记录ID和药品名称列表查询用药记录
     */
    List<ADRDrugRecord> findByAdrIdAndDrugNames(@Param("adrId") Long adrId, 
                                                 @Param("drugNames") List<String> drugNames);

    /**
     * 统计不同去激发反应的用药记录数量
     */
    List<Object[]> countByDechallenge();

    /**
     * 统计不同再激发反应的用药记录数量
     */
    List<Object[]> countByRechallenge();



    /**
     * 批量检查用药记录是否存在（根据adrId和medicineId组合）
     * @param drugRecords 用药记录列表
     * @return 存在的用药记录ID列表
     */
    List<Long> existsByDrugRecords(@Param("records") List<ADRDrugRecord> drugRecords);

    /**
     * 批量检查adrId和medicineId组合是否存在
     * @param adrId ADR ID
     * @param medicineIds 药品ID列表
     * @return 存在的(adrId, medicineId)组合列表
     */
    List<String> existsByAdrIdAndMedicineIds(@Param("adrId") Long adrId, @Param("medicineIds") List<String> medicineIds);

    /**
     * 根据adrId检查是否存在用药记录
     * @param adrId ADR ID
     * @return 存在的用药记录ID列表
     */
    List<Long> existsByAdrId(@Param("adrId") Long adrId);
    
    /**
     * 分页查询用药记录（支持关键词搜索、日期范围、排序）
     * @param keyword 关键词（药品名称或患者编号）
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param sortField 排序字段（adr_id 或 begin_use）
     * @param sortOrder 排序方向（ASC 或 DESC）
     * @param offset 偏移量
     * @param limit 限制数量
     * @return 用药记录列表
     */
    List<ADRDrugRecord> findPage(@Param("keyword") String keyword,
                                 @Param("startDate") LocalDateTime startDate,
                                 @Param("endDate") LocalDateTime endDate,
                                 @Param("sortField") String sortField,
                                 @Param("sortOrder") String sortOrder,
                                 @Param("offset") Integer offset,
                                 @Param("limit") Integer limit);
    
    /**
     * 统计符合条件的用药记录总数（用于分页）
     * @param keyword 关键词（药品名称或患者编号）
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 总记录数
     */
    Long countPage(@Param("keyword") String keyword,
                   @Param("startDate") LocalDateTime startDate,
                   @Param("endDate") LocalDateTime endDate);
}