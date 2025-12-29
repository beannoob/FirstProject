# JWT Token 传递机制详解

## 🔄 Token 传递完整流程

### 1. Token 生成流程（登录）

```
前端 POST /api/auth/login
    ↓
AuthController.login()
    ↓
AuthServiceImpl.login()
    ↓
JwtUtil.generateToken(userId, email)
    ↓
返回 Token 给前端
```

#### 代码实现：
1. **AuthController** 接收登录请求
2. **AuthService** 验证用户并调用 JwtUtil
3. **JwtUtil** 生成 JWT token
4. 前端收到 token 后存储

### 2. Token 使用流程（访问受保护的资源）

```
前端在请求头中添加: Authorization: Bearer {token}
    ↓
请求到达 Spring Boot 应用
    ↓
JwtAuthenticationInterceptor 拦截请求
    ↓
从请求头提取 Token
    ↓
JwtUtil.validateToken(token) 验证
    ↓
JwtUtil.getUserIdFromToken(token) 提取用户信息
    ↓
JwtAuthenticationContext.setCurrentUser() 设置上下文
    ↓
@JwtAuthentication 注解方法继续执行
    ↓
其他 Controller 可以通过 JwtAuthenticationContext 获取用户信息
```

## 🛠️ 核心组件

### 1. **JwtUtil** - Token 工具类
- 生成 Token
- 验证 Token
- 从 Token 提取用户信息

### 2. **JwtAuthenticationInterceptor** - 拦截器
- 拦截需要认证的请求
- 验证 Token 有效性
- 设置用户上下文

### 3. **JwtAuthenticationContext** - 上下文管理
- ThreadLocal 存储当前用户信息
- 提供静态方法获取用户信息

### 4. **@JwtAuthentication** - 自定义注解
- 标记需要认证的方法
- 控制器级或方法级注解

## 📡 Token 传递方式

### HTTP Header（主要方式）
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

### 请求参数（备用方式）
```
GET /api/users?token=eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

## 🔧 在其他 Controller 中使用

### 方式一：通过 JwtAuthenticationContext 获取用户信息
```java
@RestController
@RequestMapping("/api/users")
@JwtAuthentication  // 标记需要认证
public class UserController {
    
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        // 获取当前认证用户信息
        Long currentUserId = JwtAuthenticationContext.getCurrentUserId();
        String currentUserEmail = JwtAuthenticationContext.getCurrentUserEmail();
        
        // 检查权限或记录操作者
        System.out.println("当前用户ID: " + currentUserId);
        
        // 处理业务逻辑...
        return Result.success(userService.findById(id));
    }
}
```

### 方式二：在 Service 层使用
```java
@Service
public class UserServiceImpl implements IUserService {
    
    public User findById(Long id) {
        // 获取当前用户ID（可用于审计日志）
        Long currentUserId = JwtAuthenticationContext.getCurrentUserId();
        String operationUser = JwtAuthenticationContext.getCurrentUserEmail();
        
        // 记录操作日志
        logUserOperation(currentUserId, "查询用户", id);
        
        return userRepository.findById(id);
    }
}
```

## ⚙️ 配置和拦截规则

### WebConfig 中的拦截配置
```java
@Override
public void addInterceptors(InterceptorRegistry registry) {
    registry.addInterceptor(jwtAuthenticationInterceptor)
            .addPathPatterns("/api/users/**")        // 拦截用户API
            .addPathPatterns("/api/auth/profile")    // 拦截获取资料API
            .excludePathPatterns(
                "/api/auth/login",    // 登录接口不拦截
                "/api/auth/register"  // 注册接口不拦截
            );
}
```

## 🔒 安全性特性

1. **Token 过期**: 24小时后自动失效
2. **唯一性**: 每个 token 绑定特定用户ID和邮箱
3. **线程安全**: 使用 ThreadLocal 避免并发问题
4. **自动清理**: 请求完成后自动清理上下文
5. **灵活配置**: 可通过注解控制哪些方法需要认证

## 🚀 使用示例

### 前端调用示例
```javascript
// 登录获取 token
const response = await fetch('/api/auth/login', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ email: 'user@example.com', password: '123456' })
});

const { token } = await response.json();

// 访问受保护的资源
const protectedResponse = await fetch('/api/users/123', {
    headers: { 'Authorization': `Bearer ${token}` }
});
```

### 其他 Controller 访问用户信息
```java
@RestController
@RequestMapping("/api/adr")
@JwtAuthentication  // 需要认证
public class ADRController {
    
    @GetMapping("/my-reports")
    public Result<List<ADR>> getMyReports() {
        // 直接获取当前用户ID
        Long currentUserId = JwtAuthenticationContext.getCurrentUserId();
        
        // 查询当前用户的ADR报告
        List<ADR> myReports = adrService.findByUserId(currentUserId);
        
        return Result.success(myReports);
    }
}
```

## 📝 注意事项

1. **Token 传递**: 必须使用 `Authorization: Bearer {token}` 格式
2. **上下文安全**: 使用 ThreadLocal，无需担心线程安全问题
3. **性能**: 拦截器只在需要认证的方法上生效
4. **调试**: 可以通过 `JwtAuthenticationContext.getCurrentUser()` 获取当前用户信息进行调试
5. **清理**: 拦截器自动在请求结束后清理上下文，避免内存泄漏

## 🔍 故障排除

### 常见问题
1. **Token 无效**: 检查 token 是否过期或格式错误
2. **认证失败**: 确认请求头包含正确的 Authorization
3. **上下文为空**: 检查是否在有 @JwtAuthentication 注解的方法中调用
4. **拦截器未生效**: 检查 WebConfig 中的拦截路径配置

### 调试方法
```java
// 在任何地方添加调试信息
if (JwtAuthenticationContext.isAuthenticated()) {
    Long userId = JwtAuthenticationContext.getCurrentUserId();
    System.out.println("当前认证用户: " + userId);
} else {
    System.out.println("用户未认证");
}
```