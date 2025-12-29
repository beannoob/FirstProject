package org.example.service;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.ADR.ADR;

import java.util.List;
import java.util.Map;

/**
 * ADR(不良反应)服务接口
 * 定义不良反应记录相关的业务逻辑方法
 */
public interface ADRService {

    /**
     * 查询所有ADR记录
     * @return ADR记录列表
     */
    List<ADR> findAll();

    /**
     * 根据主键ID查询ADR记录
     * @param id 主键ID
     * @return ADR记录
     */
    ADR findById(Long id);

    /**
     * 根据病人ID查询ADR记录
     * @param patientId 病人ID
     * @return ADR记录列表
     */
    List<ADR> findByPatientId(Long patientId);

    /**
     * 根据病人姓名查询ADR记录
     * @param patientName 病人姓名
     * @return ADR记录列表
     */
    List<ADR> findByPatientName(String patientName);

    /**
     * 根据病人性别查询ADR记录
     * @param patientGender 病人性别
     * @return ADR记录列表
     */
    List<ADR> findByPatientGender(String patientGender);

    /**
     * 根据不良反应类型查询ADR记录
     * @param adrTypeNames 不良反应类型名称
     * @return ADR记录列表
     */
    List<ADR> findByAdrTypeNames(String adrTypeNames);

    /**
     * 根据器官系统查询ADR记录
     * @param organNames 器官系统名称
     * @return ADR记录列表
     */
    List<ADR> findByOrganNames(String organNames);

    /**
     * 根据报告类型查询ADR记录
     * @param adrReportTypes 报告类型
     * @return ADR记录列表
     */
    List<ADR> findByAdrReportTypes(String adrReportTypes);

    /**
     * 根据报告时间范围查询ADR记录
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return ADR记录列表
     */
    List<ADR> findByReportTimeRange(java.time.LocalDateTime startDate, java.time.LocalDateTime endDate);

    /**
     * 根据出生日期范围查询（年龄筛选）
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return ADR记录列表
     */
    List<ADR> findByBirthDateRange(java.time.LocalDateTime startDate, java.time.LocalDateTime endDate);

    /**
     * 根据药物ID查询ADR记录
     * @param drugIds 药物ID列表
     * @return ADR记录列表
     */
    List<ADR> findByDrugIds(String drugIds);

    /**
     * 根据药物名称查询ADR记录
     * @param drugNames 药物名称列表
     * @return ADR记录列表
     */
    List<ADR> findByDrugNames(String drugNames);

    /**
     * 根据不良反应结局查询ADR记录
     * @param outcome 结局
     * @return ADR记录列表
     */
    List<ADR> findByOutcome(String outcome);

    /**
     * 根据病人ID和姓名模糊查询
     * @param keyword 关键词
     * @return ADR记录列表
     */
    List<ADR> findByPatientIdOrNameLike(String keyword);

    /**
     * 分页查询ADR记录
     * @param offset 偏移量
     * @param limit 限制数量
     * @return ADR记录列表
     */
    List<ADR> findByPage(int offset, int limit);

    /**
     * 根据多个条件组合查询
     * @param patientId 病人ID
     * @param patientName 病人姓名
     * @param patientGender 病人性别
     * @param outcome 结局
     * @return ADR记录列表
     */
    List<ADR> findByConditions(Long patientId, String patientName, String patientGender, String outcome);

    /**
     * 插入新的ADR记录
     * @param adr ADR记录
     * @return 插入成功的记录数
     */
    int insert(ADR adr);

    /**
     * 更新ADR记录
     * @param adr ADR记录
     * @return 更新成功的记录数
     */
    int update(ADR adr);

    /**
     * 根据主键ID删除ADR记录
     * @param id 主键ID
     * @return 删除成功的记录数
     */
    int deleteById(Long id);

    /**
     * 根据病人ID删除ADR记录
     * @param patientId 病人ID
     * @return 删除成功的记录数
     */
    int deleteByPatientId(Long patientId);

    /**
     * 根据病人姓名删除ADR记录
     * @param patientName 病人姓名
     * @return 删除成功的记录数
     */
    int deleteByPatientName(String patientName);

    /**
     * 根据时间范围批量删除ADR记录
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return 删除成功的记录数
     */
    int deleteByTimeRange(java.time.LocalDateTime startDate, java.time.LocalDateTime endDate);

    /**
     * 根据ID检查ADR记录是否存在
     * @param id 主键ID
     * @return 是否存在
     */
    boolean existsById(Long id);

    /**
     * 根据病人ID检查ADR记录是否存在
     * @param patientId 病人ID
     * @return 是否存在
     */
    boolean existsByPatientId(Long patientId);

    /**
     * 统计所有ADR记录数量
     * @return 记录总数
     */
    Long countAll();

    /**
     * 统计指定病人的ADR记录数量
     * @param patientId 病人ID
     * @return 记录总数
     */
    Long countByPatientId(Long patientId);

    /**
     * 批量插入ADR记录
     * @param records ADR记录列表
     * @return 插入成功的记录数
     */
    int batchInsert(List<ADR> records);

    /**
     * 批量更新ADR记录
     * @param records ADR记录列表
     * @return 更新成功的记录数
     */
    int batchUpdate(List<ADR> records);

    /**
     * 获取ADR记录统计信息
     * @return 统计信息对象数组
     */
    Object[] getStatistics();

    /**
     * 统计不同性别的ADR记录数量
     * @return 性别统计列表
     */
    List<Object[]> countByGender();

    /**
     * 统计不同结局的ADR记录数量
     * @return 结局统计列表
     */
    List<Object[]> countByOutcome();

    /**
     * 查找最近添加的ADR记录
     * @param limit 限制数量
     * @return ADR记录列表
     */
    List<ADR> findRecentRecords(int limit);

    /**
     * 清空ADR表
     * @return 影响行数
     */
    int truncateTable();
    
    /**
     * 分页查询ADR记录
     * @param pageRequest 分页请求参数
     * @return 分页结果
     */
    PageResult<ADR> findPage(PageRequest pageRequest);
    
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
    List<Map<String, Object>> findMonthlyStatisticsByYearAndMonth(int year, int month);
    
    /**
     * 生成月度统计数据
     * @return 影响行数
     */
    int generateMonthlyStatistics();
}