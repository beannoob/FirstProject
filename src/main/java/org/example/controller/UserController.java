package org.example.controller;

import org.example.annotation.JwtAuthentication;
import org.example.entity.User;
import org.example.response.Result;
import org.example.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户控制器
 * 提供用户相关的 REST API
 */
@RestController
@RequestMapping("/api/users")
// 类级别移除JwtAuthentication注解，改为方法级别控制
public class UserController {

    @Autowired
    private IUserService userService;

    /**
     * 获取所有用户（需要认证）
     * GET /api/users
     */
    @GetMapping
    @JwtAuthentication
    public Result<List<User>> getAllUsers() {
        try {
            List<User> users = userService.findAll();
            return Result.success(users, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 分页查询用户（支持关键词搜索、排序）
     * GET /api/users/page?page=1&pageSize=10&keyword=xxx&sortField=xxx&sortOrder=xxx
     */
    @GetMapping("/page")
    public Result<org.example.dto.PageResult<User>> findPage(
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String sortField,
            @RequestParam(required = false, defaultValue = "DESC") String sortOrder) {
        try {
            org.example.dto.PageRequest pageRequest = new org.example.dto.PageRequest();
            pageRequest.setPage(page);
            pageRequest.setPageSize(pageSize);
            pageRequest.setKeyword(keyword);
            pageRequest.setSortField(sortField);
            pageRequest.setSortOrder(sortOrder);
            
            org.example.dto.PageResult<User> result = userService.findPage(pageRequest);
            return Result.success(result, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据 ID 获取用户
     * GET /api/users/{id}
     */
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        try {
            User user = userService.findById(id);
            if (user != null) {
                return Result.success(user, "查询成功");
            } else {
                return Result.notFound("用户不存在");
            }
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 创建新用户（无需认证）
     * POST /api/users
     */
    @PostMapping
    public Result<User> createUser(@RequestBody User user) {
        try {
            // 隐藏密码，不返回给客户端
            User createdUser = userService.createUser(user);
            createdUser.setPassword(null);
            
            return Result.success(createdUser, "创建用户成功");
        } catch (Exception e) {
            return Result.badRequest("创建用户失败: " + e.getMessage());
        }
    }

    /**
     * 更新用户信息（需要认证）
     * PUT /api/users/{id}
     */
    @PutMapping("/{id}")
    @JwtAuthentication
    public Result<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        try {
            User updatedUser = userService.updateUser(id, user);
            // 隐藏密码，不返回给客户端
            updatedUser.setPassword(null);
            
            return Result.success(updatedUser, "更新用户成功");
        } catch (RuntimeException e) {
            return Result.badRequest(e.getMessage());
        } catch (Exception e) {
            return Result.error("更新用户失败: " + e.getMessage());
        }
    }

    /**
     * 删除用户（逻辑删除）
     * DELETE /api/users/{id}
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable Long id) {
        try {
            boolean deleted = userService.deleteUser(id);
            if (deleted) {
                return Result.success("删除用户成功");
            } else {
                return Result.badRequest("删除用户失败");
            }
        } catch (RuntimeException e) {
            return Result.badRequest(e.getMessage());
        } catch (Exception e) {
            return Result.error("删除用户失败: " + e.getMessage());
        }
    }

    /**
     * 批量插入用户数据
     * POST /api/users/batch-insert
     * @param csvData CSV格式的用户数据
     * @return 插入结果
     */
    @PostMapping("/batch-insert")
    public Result<Integer> batchInsertUsers(@RequestBody String csvData) {
        try {
            if (csvData == null || csvData.trim().isEmpty()) {
                return Result.badRequest("CSV数据不能为空");
            }
            
            // 解析CSV数据
            List<User> users = parseCsvData(csvData);
            
            if (users.isEmpty()) {
                return Result.badRequest("CSV数据格式错误或无有效数据");
            }
            
            // 批量插入数据
            int insertedCount = userService.batchInsert(users);
            
            return Result.success(insertedCount, "成功插入 " + insertedCount + " 条记录");
        } catch (Exception e) {
            return Result.error("批量插入失败: " + e.getMessage());
        }
    }

    /**
     * 解析CSV数据
     * @param csvData CSV格式的数据
     * @return 用户列表
     */
    private List<User> parseCsvData(String csvData) {
        List<User> users = new ArrayList<>();
        
        // 按行分割CSV数据
        String[] lines = csvData.split("\n");
        
        if (lines.length < 2) {
            return users; // 只有标题行或没有数据
        }
        
        // 跳过标题行，从第二行开始解析数据
        for (int i = 1; i < lines.length; i++) {
            String line = lines[i].trim();
            if (line.isEmpty()) {
                continue;
            }
            
            // 分割CSV行
            String[] fields = parseCsvLine(line);
            if (fields.length < 8) {
                continue; // 数据不完整，跳过
            }
            
            try {
                    User user = new User();
                    user.setId(Long.parseLong(fields[0]));
                    user.setName(fields[1]);
                    user.setEmail(fields[2]);
                    user.setPassword(fields[4]);
                user.setCreatedAt(java.time.LocalDateTime.parse(fields[5], 
                    java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                user.setUpdatedAt(java.time.LocalDateTime.parse(fields[6], 
                    java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                user.setDeleted(Boolean.parseBoolean(fields[7]));
                
                users.add(user);
            } catch (Exception e) {
                // 跳过格式错误的行
                continue;
            }
        }
        
        return users;
    }

    /**
     * 从文件上传方式批量插入用户数据
     * POST /api/users/batch-insert-file
     * @param file CSV格式的用户数据文件
     * @return 插入结果
     */
    @PostMapping("/batch-insert-file")
    public Result<Integer> batchInsertUsersFromFile(@RequestParam("csvFile") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return Result.badRequest("文件不能为空");
            }
            
            // 读取文件内容
            String csvData = new String(file.getBytes(), StandardCharsets.UTF_8);
            
            // 解析CSV数据
            List<User> users = parseCsvData(csvData);
            
            if (users.isEmpty()) {
                return Result.badRequest("CSV文件格式错误或无有效数据");
            }
            
            // 批量插入数据
            int insertedCount = userService.batchInsert(users);
            
            return Result.success(insertedCount, "成功从文件插入 " + insertedCount + " 条记录");
        } catch (Exception e) {
            return Result.error("批量插入失败: " + e.getMessage());
        }
    }

    /**
     * 解析CSV行，支持逗号分隔和引号包围的字段
     * @param line CSV行
     * @return 字段数组
     */
    private String[] parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean inQuotes = false;
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                fields.add(currentField.toString().trim());
                currentField = new StringBuilder();
            } else {
                currentField.append(c);
            }
        }
        
        // 添加最后一个字段
        fields.add(currentField.toString().trim());
        
        return fields.toArray(new String[0]);
    }
}

