# JWT Token 验证系统使用指南

## 🎯 概述
本文档说明如何使用新实现的JWT token验证系统来保护需要认证的API端点。

## 📁 新增文件说明

### 1. 认证相关文件
- **`org.example.annotation.JwtAuthentication`** - 认证注解，标记需要验证token的方法
- **`org.example.context.JwtAuthenticationContext`** - 认证上下文，存储当前用户信息
- **`org.example.interceptor.JwtAuthenticationInterceptor`** - JWT拦截器，自动验证token
- **`org.example.config.WebConfig`** - Web配置，注册拦截器和CORS

### 2. 更新的控制器
- **`AuthController`** - 新增验证、获取资料、刷新token、登出等端点
- **`UserController`** - 添加认证保护

## 🔐 需要认证的API端点

### 需要JWT认证的端点：
```
GET  /api/users          # 获取所有用户
GET  /api/users/{id}     # 获取指定用户
POST /api/users          # 创建用户
PUT  /api/users/{id}     # 更新用户
DELETE /api/users/{id}   # 删除用户
GET  /api/auth/verify    # 验证token
GET  /api/auth/profile   # 获取用户资料
POST /api/auth/refresh   # 刷新token
POST /api/auth/logout    # 登出
```

### 不需要认证的端点：
```
POST /api/auth/login     # 用户登录
```

## 🛠️ 前端集成指南

### 1. 登录后保存Token
```javascript
const handleLogin = async () => {
    try {
        const response = await fetch('/api/auth/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                email: loginForm.email.trim(),
                password: loginForm.password
            })
        });
        
        const result = await response.json();
        
        if (result.code === 200 && result.data.isSuccess()) {
            // 登录成功，保存token
            const token = result.data.getToken();
            localStorage.setItem('jwt_token', token);
            
            // 跳转到受保护的页面
            window.location.href = '/dashboard';
        } else {
            alert('登录失败: ' + result.message);
        }
    } catch (error) {
        console.error('登录请求失败:', error);
        alert('登录请求失败');
    }
};
```

### 2. 访问需要认证的API
```javascript
// 在发送需要认证的请求时，在请求头中包含token
const fetchUserData = async () => {
    const token = localStorage.getItem('jwt_token');
    
    if (!token) {
        alert('请先登录');
        return;
    }
    
    try {
        const response = await fetch('/api/users', {
            method: 'GET',
            headers: {
                'Authorization': 'Bearer ' + token,
                'Content-Type': 'application/json'
            }
        });
        
        const result = await response.json();
        
        if (result.code === 200) {
            console.log('用户数据:', result.data);
        } else if (result.code === 401) {
            // Token无效或已过期
            alert('登录已过期，请重新登录');
            localStorage.removeItem('jwt_token');
            window.location.href = '/login';
        }
    } catch (error) {
        console.error('获取用户数据失败:', error);
    }
};
```

### 3. 验证Token有效性
```javascript
const verifyToken = async () => {
    const token = localStorage.getItem('jwt_token');
    
    if (!token) {
        return false;
    }
    
    try {
        const response = await fetch('/api/auth/verify', {
            method: 'GET',
            headers: {
                'Authorization': 'Bearer ' + token,
                'Content-Type': 'application/json'
            }
        });
        
        const result = await response.json();
        return result.code === 200;
    } catch (error) {
        console.error('Token验证失败:', error);
        return false;
    }
};
```

### 4. 获取用户资料
```javascript
const getUserProfile = async () => {
    const token = localStorage.getItem('jwt_token');
    
    try {
        const response = await fetch('/api/auth/profile', {
            method: 'GET',
            headers: {
                'Authorization': 'Bearer ' + token,
                'Content-Type': 'application/json'
            }
        });
        
        const result = await response.json();
        
        if (result.code === 200) {
            console.log('用户资料:', result.data);
            return result.data;
        } else {
            console.error('获取用户资料失败:', result.message);
            return null;
        }
    } catch (error) {
        console.error('获取用户资料失败:', error);
        return null;
    }
};
```

### 5. 刷新Token
```javascript
const refreshToken = async () => {
    const token = localStorage.getItem('jwt_token');
    
    try {
        const response = await fetch('/api/auth/refresh', {
            method: 'POST',
            headers: {
                'Authorization': 'Bearer ' + token,
                'Content-Type': 'application/json'
            }
        });
        
        const result = await response.json();
        
        if (result.code === 200) {
            // 保存新的token
            localStorage.setItem('jwt_token', result.data);
            console.log('Token刷新成功');
            return true;
        } else {
            console.error('Token刷新失败:', result.message);
            return false;
        }
    } catch (error) {
        console.error('Token刷新失败:', error);
        return false;
    }
};
```

### 6. 登出
```javascript
const logout = async () => {
    const token = localStorage.getItem('jwt_token');
    
    try {
        const response = await fetch('/api/auth/logout', {
            method: 'POST',
            headers: {
                'Authorization': 'Bearer ' + token,
                'Content-Type': 'application/json'
            }
        });
        
        const result = await response.json();
        
        // 清除本地token
        localStorage.removeItem('jwt_token');
        
        // 跳转到登录页
        window.location.href = '/login';
        
        console.log('登出成功');
    } catch (error) {
        console.error('登出失败:', error);
        // 即使后端请求失败，也清除本地token
        localStorage.removeItem('jwt_token');
        window.location.href = '/login';
    }
};
```

## 🔍 错误码说明

| 状态码 | 含义 | 处理方式 |
|--------|------|----------|
| 200 | 成功 | 正常处理响应数据 |
| 401 | 未认证 | 清除token，跳转到登录页 |
| 403 | 权限不足 | 显示权限不足信息 |
| 500 | 服务器错误 | 显示错误信息，可重试 |

## ⚠️ 注意事项

### 1. Token存储
- **推荐**：使用`localStorage`或`sessionStorage`
- **安全考虑**：在生产环境中，建议使用HttpOnly Cookie避免XSS攻击

### 2. Token传输
- 必须在HTTP请求头中携带：`Authorization: Bearer <token>`
- 或者作为查询参数：`?token=<token>`（备用方案）

### 3. 拦截器配置
- 拦截器会自动验证token并设置用户上下文
- 请求完成后会自动清理上下文，避免内存泄漏

### 4. CORS配置
- WebConfig中已经配置了跨域支持
- 允许所有来源的跨域请求（开发环境）

### 5. 性能优化
- Token有效期设置为24小时
- 可以实现token黑名单机制来强制登出

## 🧪 测试步骤

1. **启动Spring Boot应用**
2. **调用登录接口获取token**
3. **在需要认证的API请求中携带token**
4. **验证拦截器是否正常工作**
5. **测试token过期和无效的情况**

## 📝 使用示例

```bash
# 1. 登录获取token
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"123456"}'

# 2. 使用token访问受保护的接口
curl -X GET http://localhost:8080/api/users \
  -H "Authorization: Bearer <your_token>"

# 3. 验证token
curl -X GET http://localhost:8080/api/auth/verify \
  -H "Authorization: Bearer <your_token>"

# 4. 获取用户资料
curl -X GET http://localhost:8080/api/auth/profile \
  -H "Authorization: Bearer <your_token>"
```

这样，您的前端应用就可以使用JWT token来访问需要认证的API端点了！