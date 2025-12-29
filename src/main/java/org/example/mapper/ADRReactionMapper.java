package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.entity.ADR.ADRReaction;
import java.util.List;

/**
 * ADR反应 Mapper 接口
 * 定义不良反应症状相关的数据库操作方法
 */
public interface ADRReactionMapper {

    /**
     * 查询所有ADR反应
     * @return ADR反应列表
     */
    List<ADRReaction> findAll();

    /**
     * 根据ID查询ADR反应
     * @param id ADR反应ID
     * @return ADR反应对象
     */
    ADRReaction findById(Long id);

    /**
     * 根据不良反应ID查询ADR反应列表
     * @param adrId 不良反应ID
     * @return ADR反应列表
     */
    List<ADRReaction> findByAdrId(Long adrId);

    /**
     * 根据症状ID查询ADR反应
     * @param adrTypeId 症状ID
     * @return ADR反应对象
     */
    ADRReaction findByAdrTypeId(String adrTypeId);

    /**
     * 根据症状名称查询ADR反应
     * @param adrTypeName 症状名称
     * @return ADR反应列表
     */
    List<ADRReaction> findByAdrTypeName(String adrTypeName);

    /**
     * 根据器官名称查询ADR反应列表
     * @param organName 器官名称
     * @return ADR反应列表
     */
    List<ADRReaction> findByOrganName(String organName);

    /**
     * 插入ADR反应
     * @param adrReaction ADR反应对象
     * @return 插入结果
     */
    int insert(ADRReaction adrReaction);

    /**
     * 批量插入ADR反应
     * @param adrReactions ADR反应列表
     * @return 插入结果
     */
    int batchInsert(List<ADRReaction> adrReactions);

    /**
     * 更新ADR反应
     * @param adrReaction ADR反应对象
     * @return 更新结果
     */
    int update(ADRReaction adrReaction);

    /**
     * 根据ID删除ADR反应
     * @param id ADR反应ID
     * @return 删除结果
     */
    int deleteById(Long id);

    /**
     * 根据不良反应ID删除ADR反应
     * @param adrId 不良反应ID
     * @return 删除结果
     */
    int deleteByAdrId(Long adrId);

    /**
     * 根据症状ID删除ADR反应
     * @param adrTypeId 症状ID
     * @return 删除结果
     */
    int deleteByAdrTypeId(String adrTypeId);

    /**
     * 统计指定不良反应的所有反应数量
     * @param adrId 不良反应ID
     * @return 反应数量
     */
    int countByAdrId(Long adrId);

    /**
     * 清空所有ADR反应数据
     * @return 清空结果
     */
    int truncateTable();

    /**
     * 批量检查ADR反应是否存在（根据adrId和adrTypeId组合）
     * @param adrReactions ADR反应列表
     * @return 存在的ADR反应ID列表
     */
    List<Long> existsByAdrReactionRecords(@Param("records") List<ADRReaction> adrReactions);

    /**
     * 批量检查adrId和adrTypeId组合是否存在
     * @param adrId ADR ID
     * @param adrTypeIds ADR类型ID列表
     * @return 存在的(adrId, adrTypeId)组合列表
     */
    List<String> existsByAdrIdAndTypeIds(@Param("adrId") Long adrId, @Param("adrTypeIds") List<String> adrTypeIds);
    
    /**
     * 分页查询ADR反应记录（支持关键词搜索、排序）
     * @param keyword 关键词（反应类型名称）
     * @param sortField 排序字段（adr_id 或 create_time）
     * @param sortOrder 排序方向（ASC 或 DESC）
     * @param offset 偏移量
     * @param limit 限制数量
     * @return ADR反应记录列表
     */
    List<ADRReaction> findPage(@Param("keyword") String keyword,
                               @Param("sortField") String sortField,
                               @Param("sortOrder") String sortOrder,
                               @Param("offset") Integer offset,
                               @Param("limit") Integer limit);
    
    /**
     * 统计符合条件的ADR反应记录总数（用于分页）
     * @param keyword 关键词（反应类型名称）
     * @return 总记录数
     */
    Long countPage(@Param("keyword") String keyword);
}