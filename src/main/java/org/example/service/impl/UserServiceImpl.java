package org.example.service.impl;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.User;
import org.example.mapper.UserMapper;
import org.example.service.IUserService;
import org.example.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 用户服务实现类
 * 实现 IUserService 接口，处理用户相关的业务逻辑
 */
@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserMapper userMapper;

    /**
     * 查询所有用户
     */
    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    /**
     * 根据 ID 查询用户
     */
    @Override
    public User findById(Long id) {
        return userMapper.findById(id);
    }

    /**
     * 根据邮箱查询用户
     */
    @Override
    public User findByEmail(String email) {
        return userMapper.findByEmail(email);
    }




    /**
     * 创建新用户
     */
    @Override
    @Transactional
    public User createUser(User user) {
        // 检查邮箱是否已存在
        User existingUser = userMapper.findByEmail(user.getEmail());
        if (existingUser != null) {
            throw new RuntimeException("邮箱已存在: " + user.getEmail());
        }

        // 设置创建时间和更新时间
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        user.setDeleted(false);

        // 加密密码
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            String encodedPassword = PasswordUtil.encode(user.getPassword());
            user.setPassword(encodedPassword);
        }

        // 插入用户
        int result = userMapper.insert(user);
        if (result > 0) {
            return user;
        } else {
            throw new RuntimeException("创建用户失败");
        }
    }

    /**
     * 更新用户信息
     */
    @Override
    @Transactional
    public User updateUser(Long id, User user) {
        // 检查用户是否存在
        User existingUser = userMapper.findById(id);
        if (existingUser == null) {
            throw new RuntimeException("用户不存在，ID: " + id);
        }

        // 如果修改了邮箱，检查新邮箱是否已被其他用户使用
        if (!existingUser.getEmail().equals(user.getEmail())) {
            User emailUser = userMapper.findByEmail(user.getEmail());
            if (emailUser != null && !emailUser.getId().equals(id)) {
                throw new RuntimeException("邮箱已被其他用户使用: " + user.getEmail());
            }
        }

        // 设置更新时间和 ID
        user.setId(id);
        user.setUpdatedAt(LocalDateTime.now());
        // 保留原有的创建时间
        user.setCreatedAt(existingUser.getCreatedAt());

        // 更新用户
        int result = userMapper.update(user);
        if (result > 0) {
            return userMapper.findById(id);
        } else {
            throw new RuntimeException("更新用户失败");
        }
    }

    /**
     * 删除用户（逻辑删除）
     */
    @Override
    @Transactional
    public boolean deleteUser(Long id) {
        User user = userMapper.findById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在，ID: " + id);
        }

        int result = userMapper.deleteById(id);
        return result > 0;
    }

    /**
     * 物理删除用户（谨慎使用）
     */
    @Override
    @Transactional
    public boolean deleteUserPermanently(Long id) {
        int result = userMapper.deleteByIdPermanently(id);
        return result > 0;
    }

    /**
     * 批量插入用户数据
     */
    @Override
    @Transactional
    public int batchInsert(List<User> users) {
        if (users == null || users.isEmpty()) {
            return 0;
        }
        
        // 批量插入用户
        int result = userMapper.batchInsert(users);
        
        // 返回插入的记录数
        return result;
    }
    
    @Override
    public PageResult<User> findPage(PageRequest pageRequest) {
        List<User> data = userMapper.findPage(
            pageRequest.getKeyword(),
            pageRequest.getSortField(),
            pageRequest.getSortOrder(),
            pageRequest.getOffset(),
            pageRequest.getLimit()
        );
        
        Long total = userMapper.countPage(pageRequest.getKeyword());
        
        return PageResult.of(data, total, pageRequest.getPage(), pageRequest.getPageSize());
    }
}

