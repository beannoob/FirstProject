package org.example.utils;

import java.io.*;
import java.util.*;

/**
 * 模拟企业用户数据生成器
 * 生成大量真实的用户数据，格式为CSV
 */
public class MockDataGenerator {
    
    // 企业常见姓氏
    private static final String[] LAST_NAMES = {
        "李", "王", "张", "刘", "陈", "杨", "黄", "赵", "吴", "周",
        "徐", "孙", "马", "朱", "胡", "林", "郭", "何", "高", "罗",
        "梁", "宋", "郑", "谢", "韩", "唐", "冯", "于", "董", "萧",
        "程", "曹", "袁", "邓", "许", "傅", "沈", "曾", "彭", "吕",
        "苏", "卢", "蒋", "蔡", "贾", "丁", "魏", "薛", "叶", "阎"
    };
    
    // 企业常见名字
    private static final String[] FIRST_NAMES = {
        "伟", "芳", "娜", "秀英", "敏", "静", "丽", "强", "磊", "军",
        "洋", "勇", "艳", "杰", "娟", "涛", "明", "超", "秀兰", "霞",
        "平", "刚", "桂英", "建华", "晨光", "志华", "志强", "秀珍", "建国", "建华",
        "国强", "德华", "志强", "文华", "晓东", "秀芳", "丽娜", "志明", "秀英", "建军",
        "春梅", "雪梅", "丽娟", "志强", "志刚", "丽华", "秀莲", "志勇", "春花", "丽萍"
    };
    
    // 企业部门
    private static final String[] DEPARTMENTS = {
        "技术部", "销售部", "市场部", "人力资源部", "财务部", 
        "运营部", "产品部", "客服部", "行政部", "采购部",
        "研发部", "质量部", "法务部", "公关部", "商务部",
        "项目管理部", "数据分析部", "网络安全部", "UI设计部", "测试部"
    };
    
    // 企业职位
    private static final String[] POSITIONS = {
        "软件工程师", "高级工程师", "技术专家", "架构师", "项目经理",
        "销售经理", "销售代表", "客户经理", "市场专员", "产品经理",
        "人事专员", "财务分析师", "运营专员", "客服代表", "行政助理",
        "UI设计师", "测试工程师", "数据分析师", "网络工程师", "法务专员"
    };
    
    // 企业邮箱域名
    private static final String[] EMAIL_DOMAINS = {
        "company.com", "enterprise.com", "corp.com", "business.com", 
        "organization.com", "tech.com", "solutions.com", "services.com"
    };
    
    // 手机号段
    private static final String[] PHONE_PREFIXES = {
        "138", "139", "136", "137", "135", "134", "150", "151", "152", "158",
        "159", "188", "187", "182", "183", "184", "178", "176", "175", "173",
        "130", "131", "132", "155", "156", "185", "186", "145", "147", "176"
    };
    
    private static final Random random = new Random(42); // 使用固定种子保证可重复性
    
    /**
     * 生成CSV格式的用户数据
     */
    public static void generateUsersCSV(int count, String outputPath) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputPath))) {
            // 写入表头
            writer.println("name,email,phone,password,department,position,created_at");
            
            for (int i = 1; i <= count; i++) {
                String userData = generateSingleUser(i);
                writer.println(userData);
                
                // 每10000条数据显示进度
                if (i % 10000 == 0) {
                    System.out.println("已生成 " + i + " 条用户数据");
                }
            }
        }
        System.out.println("数据生成完成: " + count + " 条用户数据已保存到: " + outputPath);
    }
    
    /**
     * 生成单个用户数据
     */
    private static String generateSingleUser(int index) {
        // 生成姓名
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        String firstName = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
        String name = lastName + firstName;
        
        // 生成邮箱
        String email = generateEmail(name, index);
        
        // 生成手机号
        String phone = generatePhone();
        
        // 生成密码（简单加密）
        String password = generatePassword();
        
        // 生成部门
        String department = DEPARTMENTS[random.nextInt(DEPARTMENTS.length)];
        
        // 生成职位
        String position = POSITIONS[random.nextInt(POSITIONS.length)];
        
        // 生成创建时间（在过去一年内随机）
        String createdAt = generateRandomDate();
        
        return String.join(",", escapeCsv(name), email, phone, password, department, position, createdAt);
    }
    
    /**
     * 生成邮箱
     */
    private static String generateEmail(String name, int index) {
        String domain = EMAIL_DOMAINS[random.nextInt(EMAIL_DOMAINS.length)];
        
        // 多种邮箱格式
        int format = random.nextInt(4);
        String emailLocalPart;
        
        switch (format) {
            case 0: // 姓名全拼
                emailLocalPart = pinyin(name) + index;
                break;
            case 1: // 姓名+部门简称
                emailLocalPart = pinyin(name) + "." + getDepartmentAbbr();
                break;
            case 2: // 姓名缩写
                emailLocalPart = getInitial(name) + index;
                break;
            default: // 姓名_数字
                emailLocalPart = pinyin(name) + "_" + index;
                break;
        }
        
        return emailLocalPart + "@" + domain;
    }
    
    /**
     * 生成手机号
     */
    private static String generatePhone() {
        String prefix = PHONE_PREFIXES[random.nextInt(PHONE_PREFIXES.length)];
        String suffix = String.format("%08d", random.nextInt(100000000));
        return prefix + suffix;
    }
    
    /**
     * 生成密码
     */
    private static String generatePassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder password = new StringBuilder();
        
        // 密码长度8-12位
        int length = 8 + random.nextInt(5);
        
        for (int i = 0; i < length; i++) {
            password.append(chars.charAt(random.nextInt(chars.length())));
        }
        
        // 添加一些特殊字符
        if (random.nextBoolean()) {
            password.append("!");
        }
        if (random.nextBoolean()) {
            password.append("@");
        }
        
        return password.toString();
    }
    
    /**
     * 生成随机日期（过去一年内）
     */
    private static String generateRandomDate() {
        long now = System.currentTimeMillis();
        long oneYear = 365L * 24 * 60 * 60 * 1000; // 一年毫秒数
        long randomTime = now - random.nextInt((int) oneYear);
        
        java.time.LocalDateTime dateTime = java.time.LocalDateTime.ofEpochSecond(
            randomTime / 1000, 0, java.time.ZoneOffset.UTC);
        
        return dateTime.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    // 工具方法
    private static String pinyin(String chinese) {
        // 简单的汉字转拼音（这里用英文替代）
        StringBuilder sb = new StringBuilder();
        for (char c : chinese.toCharArray()) {
            sb.append((char)('a' + (c % 26)));
        }
        return sb.toString();
    }
    
    private static String getDepartmentAbbr() {
        String[] abbrs = {"tech", "sales", "market", "hr", "finance", "ops", "product", "support"};
        return abbrs[random.nextInt(abbrs.length)];
    }
    
    private static String getInitial(String name) {
        return name.substring(0, 1).toLowerCase() + name.substring(1, 2);
    }
    
    private static String escapeCsv(String value) {
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
    
    /**
     * 主函数 - 生成不同规模的用户数据
     */
    public static void main(String[] args) throws IOException {
        System.out.println("开始生成模拟用户数据...");
        
        // 生成不同规模的数据集
        generateUsersCSV(1000, "users_1k.csv");      // 1千条
        generateUsersCSV(10000, "users_10k.csv");    // 1万条  
        generateUsersCSV(100000, "users_100k.csv");  // 10万条
        generateUsersCSV(1000000, "users_1m.csv");   // 100万条
        
        System.out.println("所有数据集生成完成！");
    }
}