# MyBatis ADRDrugRecord 数据访问层使用指南

## 概述

本指南介绍如何使用基于MyBatis的ADR用药记录数据访问层，包括实体类、Mapper接口、Service层和RESTful API的使用方法。

## 文件结构

```
src/main/java/org/example/
├── entity/
│   ├── ADRDrugRecord.java              # ADR用药记录实体类
│   └── ADRDrugRecordStatistics.java    # 统计信息实体类
├── mapper/
│   └── ADRDrugRecordMapper.java        # MyBatis Mapper接口
├── service/
│   └── ADRDrugRecordService.java       # 业务逻辑服务类
└── controller/
    └── ADRDrugRecordController.java    # RESTful API控制器

src/main/resources/mapper/
└── ADRDrugRecordMapper.xml             # MyBatis XML映射文件
```

## 快速开始

### 1. 环境配置

确保你的Spring Boot项目中包含以下依赖：

```xml
<!-- Spring Boot Starter Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- MyBatis Spring Boot Starter -->
<dependency>
    <groupId>org.mybatis.spring.boot</groupId>
    <artifactId>mybatis-spring-boot-starter</artifactId>
    <version>2.3.1</version>
</dependency>

<!-- MySQL Connector -->
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
</dependency>
```

### 2. 数据库表结构

使用之前提供的 `create_adr_drug_table.sql` 文件创建数据表。

### 3. Spring Boot配置

在 `application.properties` 中配置MyBatis：

```properties
# MyBatis 配置
mybatis.mapper-locations=classpath:mapper/*.xml
mybatis.type-aliases-package=org.example.entity
mybatis.configuration.map-underscore-to-camel-case=true

# 数据库连接配置
spring.datasource.url=jdbc:mysql://localhost:3306/medicine?useSSL=false&serverTimezone=UTC&characterEncoding=utf8&allowPublicKeyRetrieval=true&nullCatalogMeansCurrent=true
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

### 4. 启用Mapper扫描

在Spring Boot主类或配置类上添加Mapper扫描注解：

```java
@SpringBootApplication
@MapperScan("org.example.mapper")
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

## 使用示例

### 1. 创建用药记录

```java
@Service
public class DrugRecordExample {
    
    @Autowired
    private ADRDrugRecordService drugRecordService;
    
    public void createDrugRecord() {
        // 创建单个用药记录
        ADRDrugRecord record = new ADRDrugRecord();
        record.setAdrId(1);
        record.setMedicineId("MED001");
        record.setMedicineName("阿司匹林");
        record.setActiveIngredient("阿司匹林");
        record.setDosage(100);
        record.setUnit("mg");
        record.setFreq("tid");
        record.setBeginUse(LocalDateTime.now().minusDays(10));
        record.setLastUse(LocalDateTime.now());
        record.setDechallenge("positive");
        record.setDechallengeResult("improved");
        
        boolean success = drugRecordService.addDrugRecord(record);
        System.out.println("添加结果: " + success);
        
        // 批量添加用药记录
        List<ADRDrugRecord> records = new ArrayList<>();
        // ... 添加多个记录到列表中
        boolean batchSuccess = drugRecordService.batchAddDrugRecords(records);
        System.out.println("批量添加结果: " + batchSuccess);
    }
}
```

### 2. 查询用药记录

```java
public void queryDrugRecords() {
    // 根据ID查询
    ADRDrugRecord record = drugRecordService.getDrugRecordById(1L);
    
    // 根据ADR记录ID查询所有相关用药记录
    List<ADRDrugRecord> records = drugRecordService.getDrugRecordsByAdrId(1);
    
    // 根据药品名称查询
    List<ADRDrugRecord> aspirinRecords = drugRecordService.getDrugRecordsByMedicineName("阿司匹林");
    
    // 获取正在用药的记录
    List<ADRDrugRecord> currentlyUsing = drugRecordService.getCurrentlyUsingDrugRecords();
    
    // 获取统计信息
    ADRDrugRecordStatistics stats = drugRecordService.getDrugRecordStatistics();
    System.out.println("总记录数: " + stats.getTotalRecords());
    System.out.println("唯一ADR记录数: " + stats.getUniqueAdrCount());
    System.out.println("正在用药记录数: " + stats.getCurrentlyUsingCount());
}
```

### 3. 更新和删除

```java
public void updateAndDeleteDrugRecords() {
    // 更新用药记录
    ADRDrugRecord record = drugRecordService.getDrugRecordById(1L);
    if (record != null) {
        record.setDosage(150);
        record.setNotes("剂量调整");
        boolean updated = drugRecordService.updateDrugRecord(record);
        System.out.println("更新结果: " + updated);
    }
    
    // 删除用药记录
    boolean deleted = drugRecordService.deleteDrugRecord(1L);
    System.out.println("删除结果: " + deleted);
    
    // 根据ADR记录ID删除所有相关用药记录
    boolean deletedAll = drugRecordService.deleteDrugRecordsByAdrId(1);
    System.out.println("批量删除结果: " + deletedAll);
}
```

### 4. 使用ADRDrugRecord实体类的业务方法

```java
public void useEntityBusinessMethods() {
    // 假设从数据库获取了一个用药记录
    ADRDrugRecord record = drugRecordService.getDrugRecordById(1L);
    
    if (record != null) {
        // 使用实体的业务方法
        LocalDateTime startTime = record.getTime().getStart();
        LocalDateTime endTime = record.getTime().getEnd();
        System.out.println("用药时长: " + java.time.Duration.between(startTime, endTime).toDays() + " 天");
        
        // 检查是否包含特定药品名称
        List<String> medicineNames = Arrays.asList("阿司匹林", "青霉素", "头孢");
        if (record.containNames(medicineNames)) {
            System.out.println("记录包含指定的药品");
        }
        
        // 比较用药时间
        ADRDrugRecord anotherRecord = drugRecordService.getDrugRecordById(2L);
        if (anotherRecord != null) {
            int compareResult = record.compareTo(anotherRecord);
            System.out.println("比较结果: " + (compareResult > 0 ? "当前记录时间较晚" : "当前记录时间较早"));
        }
    }
}
```

### 5. RESTful API使用

启动Spring Boot应用后，可以通过HTTP请求访问API：

```bash
# 获取所有用药记录
curl http://localhost:8080/api/adr-drug-records

# 根据ID获取用药记录
curl http://localhost:8080/api/adr-drug-records/1

# 根据ADR记录ID获取用药记录
curl http://localhost:8080/api/adr-drug-records/adr/1

# 获取正在用药的记录
curl http://localhost:8080/api/adr-drug-records/currently-using

# 获取统计信息
curl http://localhost:8080/api/adr-drug-records/statistics

# 添加新的用药记录
curl -X POST http://localhost:8080/api/adr-drug-records \
  -H "Content-Type: application/json" \
  -d '{"adrId": 1, "medicineId": "MED001", "medicineName": "阿司匹林", ...}'
```

## 高级功能

### 1. 复杂查询示例

```java
public void advancedQueries() {
    // 根据时间范围查询
    LocalDateTime startDate = LocalDateTime.now().minusMonths(1);
    LocalDateTime endDate = LocalDateTime.now();
    List<ADRDrugRecord> records = drugRecordService.getDrugRecordsByBeginUseRange(startDate, endDate);
    
    // 获取指定ADR记录中用量最大的用药记录
    List<ADRDrugRecord> topDosageRecords = drugRecordService.getTopDosageDrugRecordsByAdrId(1);
    
    // 获取用药时间最长的记录
    List<ADRDrugRecord> longestDurationRecords = drugRecordService.getLongestDurationDrugRecords();
    
    // 获取最近添加的记录
    List<ADRDrugRecord> recentRecords = drugRecordService.getRecentDrugRecords(10);
}
```

### 2. 批量操作

```java
public void batchOperations() {
    // 批量更新
    List<ADRDrugRecord> records = drugRecordService.getDrugRecordsByAdrId(1);
    records.forEach(record -> record.setNotes("批量更新标记"));
    boolean batchUpdated = drugRecordService.batchUpdateDrugRecords(records);
    
    // 根据时间范围删除
    LocalDateTime startDate = LocalDateTime.now().minusYears(1);
    LocalDateTime endDate = LocalDateTime.now().minusMonths(1);
    boolean deleted = drugRecordService.deleteDrugRecordsByTimeRange(startDate, endDate);
}
```

## 注意事项

1. **事务管理**: Service层方法建议添加 `@Transactional` 注解确保数据一致性
2. **异常处理**: 建议在Service层处理MyBatis的SQLException
3. **分页查询**: 对于大量数据查询，建议实现分页功能
4. **缓存**: 可以使用Spring Cache或MyBatis二级缓存提高性能
5. **安全性**: 在生产环境中，注意SQL注入防护和数据加密
6. **性能优化**: 根据实际使用情况调整数据库索引和查询策略

## 故障排除

### 常见问题

1. **Mapper接口未找到**: 检查 `@MapperScan` 注解配置
2. **SQL语法错误**: 验证SQL语句和字段名映射
3. **类型转换错误**: 检查实体类字段类型与数据库字段类型的对应关系
4. **连接超时**: 调整数据库连接池配置
5. **内存溢出**: 对于大数据量操作，考虑分批处理

### 调试建议

1. 开启MyBatis日志查看执行的SQL语句
2. 使用数据库连接池监控工具检查连接状态
3. 分析慢查询日志优化性能
4. 使用数据库管理工具验证数据完整性

## 扩展功能

可以根据业务需求添加以下功能：

1. **数据验证**: 使用Bean Validation注解
2. **审计日志**: 记录数据变更历史
3. **多数据源支持**: 支持读写分离
4. **分布式事务**: 使用分布式事务管理器
5. **数据加密**: 对敏感字段进行加密存储
6. **备份恢复**: 实现数据的备份和恢复机制

通过本指南，你应该能够有效地使用基于MyBatis的ADR用药记录数据访问层来满足你的业务需求。