package org.example.service;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.User;
import java.util.List;

/**
 * 用户服务接口
 * 定义用户相关的业务操作方法
 * 
 * 使用接口的好处：
 * 1. 便于单元测试（可以创建 Mock 实现）
 * 2. 符合依赖倒置原则（依赖接口而非具体实现）
 * 3. 便于扩展（可以有多个实现类）
 * 4. 提高代码的可维护性和可测试性
 */
public interface IUserService {

    /**
     * 查询所有用户
     * @return 用户列表
     */
    List<User> findAll();

    /**
     * 根据 ID 查询用户
     * @param id 用户ID
     * @return 用户对象，如果不存在返回 null
     */
    User findById(Long id);

    /**
     * 根据邮箱查询用户
     * @param email 邮箱地址
     * @return 用户对象，如果不存在返回 null
     */
    User findByEmail(String email);

    /**
     * 创建新用户
     * @param user 用户对象
     * @return 创建成功的用户对象（包含生成的ID）
     * @throws RuntimeException 如果邮箱已存在或创建失败
     */
    User createUser(User user);

    /**
     * 更新用户信息
     * @param id 用户ID
     * @param user 要更新的用户信息
     * @return 更新后的用户对象
     * @throws RuntimeException 如果用户不存在、邮箱冲突或更新失败
     */
    User updateUser(Long id, User user);

    /**
     * 批量插入用户数据
     * @param users 用户列表
     * @return 插入成功的记录数
     */
    int batchInsert(List<User> users);

    /**
     * 删除用户（逻辑删除）
     * @param id 用户ID
     * @return 删除成功返回 true，否则返回 false
     * @throws RuntimeException 如果用户不存在
     */
    boolean deleteUser(Long id);

    /**
     * 物理删除用户（谨慎使用）
     * @param id 用户ID
     * @return 删除成功返回 true，否则返回 false
     */
    boolean deleteUserPermanently(Long id);
    
    /**
     * 分页查询用户（支持关键词搜索、排序）
     * @param pageRequest 分页请求参数
     * @return 分页结果
     */
    PageResult<User> findPage(PageRequest pageRequest);
}

