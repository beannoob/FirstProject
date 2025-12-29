package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.entity.User;
import java.util.List;

/**
 * 用户 Mapper 接口
 * 定义用户相关的数据库操作方法
 */
public interface UserMapper {

    /**
     * 查询所有用户（不包括已删除的）
     */
    List<User> findAll();

    /**
     * 根据 ID 查询用户
     */
    User findById(Long id);

    /**
     * 根据邮箱查询用户
     */
    User findByEmail(String email);



    /**
     * 插入新用户
     */
    int insert(User user);

    /**
     * 更新用户信息
     */
    int update(User user);

    /**
     * 根据 ID 删除用户（逻辑删除）
     */
    int deleteById(Long id);

    /**
     * 物理删除用户（谨慎使用）
     */
    int deleteByIdPermanently(Long id);

    /**
     * 批量插入用户数据
     */
    int batchInsert(@Param("records") List<User> records);

    /**
     * 批量检查邮箱是否存在
     * @param emails 邮箱列表
     * @return 存在的邮箱列表
     */
    List<String> existsByEmails(@Param("emails") List<String> emails);


    
    /**
     * 分页查询用户（支持关键词搜索、排序）
     * @param keyword 关键词（姓名、邮箱或手机号）
     * @param sortField 排序字段（id 或 created_at）
     * @param sortOrder 排序方向（ASC 或 DESC）
     * @param offset 偏移量
     * @param limit 限制数量
     * @return 用户列表
     */
    List<User> findPage(@Param("keyword") String keyword,
                        @Param("sortField") String sortField,
                        @Param("sortOrder") String sortOrder,
                        @Param("offset") Integer offset,
                        @Param("limit") Integer limit);
    
    /**
     * 统计符合条件的用户总数（用于分页）
     * @param keyword 关键词（姓名、邮箱或手机号）
     * @return 总记录数
     */
    Long countPage(@Param("keyword") String keyword);
}

