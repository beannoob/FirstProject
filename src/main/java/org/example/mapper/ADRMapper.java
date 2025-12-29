package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.entity.ADR.ADR;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface ADRMapper {
    /**
     * 查询所有ADR记录
     */
    List<ADR> findAll();

    /**
     * 根据主键ID查询ADR记录
     */
    ADR findById(Long id);

    /**
     * 根据病人ID查询ADR记录
     */
    List<ADR> findByPatientId(@Param("patientId") Long patientId);

    /**
     * 根据病人姓名查询ADR记录
     */
    List<ADR> findByPatientName(@Param("patientName") String patientName);

    /**
     * 根据病人性别查询ADR记录
     */
    List<ADR> findByPatientGender(@Param("patientGender") String patientGender);

    /**
     * 根据不良反应类型查询ADR记录
     */
    List<ADR> findByAdrTypeNames(@Param("adrTypeNames") String adrTypeNames);

    /**
     * 插入新的ADR记录
     */
    int insert(ADR adr);

    /**
     * 更新ADR记录
     */
    int update(ADR adr);

    /**
     * 根据主键ID删除ADR记录
     */
    int deleteById(Long id);

    /**
     * 根据病人ID删除ADR记录
     */
    int deleteByPatientId(@Param("patientId") Long patientId);

    /**
     * 根据病人姓名删除ADR记录
     */
    int deleteByPatientName(@Param("patientName") String patientName);

    /**
     * 根据病人ID检查ADR记录是否存在
     */
    boolean existsById(@Param("id") Long id);

    /**
     * 根据病人ID检查ADR记录是否存在
     */
    boolean existsByPatientId(@Param("patientId") Long patientId);

    /**
     * 统计所有ADR记录数量
     */
    Long countAll();

    /**
     * 统计指定病人的ADR记录数量
     */
    Long countByPatientId(@Param("patientId") Long patientId);

    /**
     * 根据器官系统查询ADR记录
     */
    List<ADR> findByOrganNames(@Param("organNames") String organNames);

    /**
     * 根据报告类型查询ADR记录
     */
    List<ADR> findByAdrReportTypes(@Param("adrReportTypes") String adrReportTypes);

    /**
     * 根据报告时间范围查询ADR记录
     */
    List<ADR> findByReportTimeRange(@Param("startDate") LocalDateTime startDate,
                                   @Param("endDate") LocalDateTime endDate);

    /**
     * 根据出生日期范围查询（年龄筛选）
     */
    List<ADR> findByBirthDateRange(@Param("startDate") LocalDateTime startDate,
                                  @Param("endDate") LocalDateTime endDate);

    /**
     * 根据药物ID查询ADR记录
     */
    List<ADR> findByDrugIds(@Param("drugIds") String drugIds);

    /**
     * 根据药物名称查询ADR记录
     */
    List<ADR> findByDrugNames(@Param("drugNames") String drugNames);

    /**
     * 根据不良反应结局查询ADR记录
     */
    List<ADR> findByOutcome(@Param("outcome") String outcome);

    /**
     * 查找最近添加的ADR记录
     */
    List<ADR> findRecentRecords(int limit);

    /**
     * 批量插入ADR记录
     */
    int batchInsert(@Param("records") List<ADR> records);

    /**
     * 批量更新ADR记录
     */
    int batchUpdate(@Param("records") List<ADR> records);

    /**
     * 根据时间范围批量删除ADR记录
     */
    int deleteByTimeRange(@Param("startDate") LocalDateTime startDate,
                          @Param("endDate") LocalDateTime endDate);

    /**
     * 清空所有ADR记录（谨慎使用）
     */
    int truncateTable();

    /**
     * 统计不同性别的ADR记录数量
     */
    List<Object[]> countByGender();

    /**
     * 统计不同结局的ADR记录数量
     */
    List<Object[]> countByOutcome();

    /**
     * 获取ADR记录统计信息
     */
    Object[] getStatistics();

    /**
     * 根据病人ID和姓名模糊查询
     */
    List<ADR> findByPatientIdOrNameLike(@Param("keyword") String keyword);

    /**
     * 分页查询ADR记录
     */
    List<ADR> findByPage(@Param("offset") int offset, @Param("limit") int limit);

    /**
     * 根据多个条件组合查询
     */
    List<ADR> findByConditions(@Param("patientId") Long patientId,
                              @Param("patientName") String patientName,
                              @Param("patientGender") String patientGender,
                              @Param("outcome") String outcome);

    /**
     * 批量检查病人ID是否存在
     * @param patientIds 病人ID列表
     * @return 存在的病人ID列表
     */
    List<Long> existsByPatientIds(@Param("patientIds") List<Long> patientIds);

    /**
     * 批量检查ADR记录是否存在
     * @param patientId 病人ID
     * @param patientName 病人姓名
     * @return 存在的ADR记录ID列表
     */
    List<Long> existsByPatientInfo(@Param("patientId") Long patientId, 
                                   @Param("patientName") String patientName);
    
    /**
     * 分页查询ADR记录（支持关键词搜索、日期范围、排序）
     * @param keyword 关键词（患者编号或患者姓名）
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param sortField 排序字段（patient_id 或 create_time）
     * @param sortOrder 排序方向（ASC 或 DESC）
     * @param offset 偏移量
     * @param limit 限制数量
     * @return ADR记录列表
     */
    List<ADR> findPageWithConditions(@Param("keyword") String keyword,
                                      @Param("startDate") LocalDateTime startDate,
                                      @Param("endDate") LocalDateTime endDate,
                                      @Param("sortField") String sortField,
                                      @Param("sortOrder") String sortOrder,
                                      @Param("offset") Integer offset,
                                      @Param("limit") Integer limit);
    
    /**
     * 统计符合条件的ADR记录总数（用于分页）
     * @param keyword 关键词（患者编号或患者姓名）
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 总记录数
     */
    Long countPageWithConditions(@Param("keyword") String keyword,
                                  @Param("startDate") LocalDateTime startDate,
                                  @Param("endDate") LocalDateTime endDate);
    
    /**
     * 生成月度统计数据
     */
    int generateMonthlyStatistics();
    
    /**
     * 获取所有月度统计数据
     * @return 月度统计数据列表
     */
    List<Map<String, Object>> findAllMonthlyStatistics();
    
    /**
     * 根据年份和月份获取月度统计数据
     * @param year 年份
     * @param month 月份
     * @return 月度统计数据列表
     */
    List<Map<String, Object>> findMonthlyStatisticsByYearAndMonth(@Param("year") int year, @Param("month") int month);
}