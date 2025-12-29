package org.example.service.impl;

import org.example.entity.User;
import org.example.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

/**
 * Spring Security的UserDetailsService实现类
 * 用于加载用户信息进行认证
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private IUserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 从数据库获取用户信息（使用邮箱作为用户名）
        User user = userService.findByEmail(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在: " + username);
        }
        
        // 创建Spring Security的UserDetails对象
        // 注意：这里简单处理，实际应用中应该从数据库获取用户权限
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),  // 使用email作为用户名
                user.getPassword(),
                new ArrayList<>() // 暂时不处理权限
        );
    }
}