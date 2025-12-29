package org.example.context;

import org.example.entity.User;

/**
 * JWT 认证上下文
 * 用于在请求处理过程中存储当前认证用户信息
 */
public class JwtAuthenticationContext {
    
    private static final ThreadLocal<UserContext> currentUser = new ThreadLocal<>();
    
    /**
     * 设置当前用户
     * @param user 用户信息
     */
    public static void setCurrentUser(UserContext user) {
        currentUser.set(user);
    }
    
    /**
     * 获取当前用户
     * @return 当前用户信息，如果未认证则返回null
     */
    public static UserContext getCurrentUser() {
        return currentUser.get();
    }
    
    /**
     * 获取当前用户ID
     * @return 用户ID，如果未认证则返回null
     */
    public static Long getCurrentUserId() {
        UserContext user = currentUser.get();
        return user != null ? user.getUserId() : null;
    }
    
    /**
     * 获取当前用户邮箱
     * @return 用户邮箱，如果未认证则返回null
     */
    public static String getCurrentUserEmail() {
        UserContext user = currentUser.get();
        return user != null ? user.getEmail() : null;
    }
    
    /**
     * 检查是否已认证
     * @return 已认证返回true，否则返回false
     */
    public static boolean isAuthenticated() {
        return currentUser.get() != null;
    }
    
    /**
     * 清除当前用户信息
     */
    public static void clear() {
        currentUser.remove();
    }
    
    /**
     * 用户上下文信息
     */
    public static class UserContext {
        private Long userId;
        private String email;
        
        public UserContext() {}
        
        public UserContext(Long userId, String email) {
            this.userId = userId;
            this.email = email;
        }
        
        public Long getUserId() {
            return userId;
        }
        
        public void setUserId(Long userId) {
            this.userId = userId;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        @Override
        public String toString() {
            return "UserContext{" +
                    "userId=" + userId +
                    ", email='" + email + '\'' +
                    '}';
        }
    }
}