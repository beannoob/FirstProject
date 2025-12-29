package org.example;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 百万级数据生成器 - 测试版本
 * 先生成少量数据进行测试
 */
public class DataGeneratorTest {
    
    private static final Random random = new Random();
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    // 姓名库
    private static final String[] lastNames = {
        "王", "李", "张", "刘", "陈", "杨", "黄", "赵", "吴", "周",
        "徐", "孙", "马", "朱", "胡", "林", "郭", "何", "高", "罗",
        "郑", "梁", "宋", "谢", "唐", "韩", "曹", "许", "邓", "萧",
        "田", "董", "袁", "潘", "于", "蒋", "蔡", "余", "杜", "叶"
    };
    
    private static final String[] firstNames = {
        "伟", "芳", "娜", "秀英", "敏", "静", "丽", "强", "磊", "军",
        "洋", "勇", "艳", "杰", "娟", "涛", "明", "超", "秀兰", "霞",
        "平", "刚", "桂英", "建华", "志强", "秀珍", "建国", "丹", "晨", "宇",
        "浩然", "思源", "文博", "梓涵", "雨涵", "子轩", "梓豪", "欣怡", "子涵", "紫涵",
        "天宇", "诗涵", "浩然", "子涵", "雨涵", "雅文", "思雨", "子轩", "雅琪", "文博"
    };
    
    // 公司域名库
    private static final String[] domains = {
        "gmail.com", "163.com", "qq.com", "126.com", "sina.com", "sohu.com",
        "hotmail.com", "yahoo.com.cn", "live.com", "msn.com", "foxmail.com",
        "yeah.net", "tom.com", "etang.com", "mail.com", "126.com"
    };
    
    // 药品名称库
    private static final String[] medicineNames = {
        "阿莫西林胶囊", "头孢拉定胶囊", "阿奇霉素片", "左氧氟沙星片", "氨茶碱注射液",
        "硝酸甘油片", "硝苯地平缓释片", "美托洛尔片", "缬沙坦胶囊", "氢氯噻嗪片",
        "二甲双胍缓释片", "格列齐特片", "胰岛素注射液", "甲硝唑片", "替硝唑片",
        "氟康唑片", "酮康唑乳膏", "地塞米松软膏", "氢化可的松软膏", "布洛芬缓释胶囊",
        "对乙酰氨基酚片", "阿司匹林肠溶片", "华法林钠片", "氯吡格雷片", "阿托伐他汀钙片",
        "辛伐他汀片", "普伐他汀钠片", "瑞舒伐他汀钙片", "非洛地平缓释片", "尼群地平片"
    };
    
    // 药物成分库
    private static final String[] activeIngredients = {
        "阿莫西林", "头孢拉定", "阿奇霉素", "左氧氟沙星", "氨茶碱",
        "硝酸甘油", "硝苯地平", "美托洛尔", "缬沙坦", "氢氯噻嗪",
        "二甲双胍", "格列齐特", "胰岛素", "甲硝唑", "替硝唑",
        "氟康唑", "酮康唑", "地塞米松", "氢化可的松", "布洛芬",
        "对乙酰氨基酚", "阿司匹林", "华法林", "氯吡格雷", "阿托伐他汀",
        "辛伐他汀", "普伐他汀", "瑞舒伐他汀", "非洛地平", "尼群地平"
    };
    
    // 不良反应症状库
    private static final String[] symptomNames = {
        "皮疹", "恶心", "呕吐", "腹泻", "头痛", "头晕", "失眠", "嗜睡",
        "发热", "寒战", "腹痛", "腹胀", "食欲不振", "便秘", "口干",
        "视力模糊", "耳鸣", "心悸", "胸闷", "气促", "血压升高", "血糖异常",
        "肝功能异常", "肾功能异常", "血小板减少", "白细胞减少", "过敏反应",
        "药物性皮炎", "剥脱性皮炎", "Stevens-Johnson综合征"
    };
    
    // 器官系统库
    private static final String[] organSystems = {
        "皮肤", "消化系统", "神经系统", "循环系统", "呼吸系统", "泌尿系统",
        "内分泌系统", "血液系统", "免疫系统", "生殖系统", "骨骼系统",
        "肌肉系统", "精神心理", "感官系统", "代谢系统"
    };
    
    /**
     * 生成User数据
     */
    public static void generateUserData(int count) throws IOException {
        StringBuilder data = new StringBuilder();
        data.append("id,name,email,phone,password,age,gender,address,create_time,update_time\n");
        
        for (int i = 1; i <= count; i++) {
            // 生成随机姓名
            String lastName = lastNames[random.nextInt(lastNames.length)];
            String firstName = firstNames[random.nextInt(firstNames.length)];
            String name = lastName + firstName;
            
            // 生成邮箱
            String email = generateRandomString(6, 12) + "@" + domains[random.nextInt(domains.length)];
            
            // 生成手机号 (中国手机号格式)
            String phone = "1" + (3 + random.nextInt(7)) + String.format("%08d", random.nextInt(100000000));
            
            // 生成密码 (MD5加密的占位符)
            String password = generateRandomString(8, 15);
            
            // 生成年龄 (18-80岁)
            int age = 18 + random.nextInt(63);
            
            // 生成性别
            String gender = random.nextBoolean() ? "男" : "女";
            
            // 生成地址
            String address = "北京市朝阳区建国路" + random.nextInt(1000) + "号";
            
            // 生成时间
            LocalDateTime createTime = generateRandomDate(2020, 2024);
            LocalDateTime updateTime = createTime.plusDays(random.nextInt(365));
            
            data.append(String.format("%d,%s,%s,%s,%s,%d,%s,%s,%s,%s\n",
                i, name, email, phone, password, age, gender, address,
                createTime.format(dateTimeFormatter), updateTime.format(dateTimeFormatter)));
            
            if (i % 1000 == 0) {
                System.out.println("已生成User数据: " + i + "/" + count);
            }
        }
        
        writeToFile("user_data_test.txt", data.toString());
    }
    
    /**
     * 生成ADR数据
     */
    public static void generateADRData(int count) throws IOException {
        StringBuilder data = new StringBuilder();
        data.append("id,patient_name,patient_id,gender,age,birth_date,weight,height,bmi," +
                   "medicine_name,medicine_id,reaction_type,severity,onset_time,end_time," +
                   "outcome,doctor_name,department,hospital,report_time,create_time,update_time\n");
        
        for (int i = 1; i <= count; i++) {
            // 生成病人信息
            String patientName = generateRandomChineseName();
            String patientId = String.format("%08d", random.nextInt(100000000));
            String gender = random.nextBoolean() ? "男" : "女";
            int age = 1 + random.nextInt(99);
            String birthDate = generateBirthDate(age);
            float weight = 20 + random.nextFloat(70); // 20-90kg
            float height = 120 + random.nextFloat(100); // 120-220cm
            float bmi = weight / ((height/100) * (height/100));
            
            // 生成药物信息
            String medicineName = medicineNames[random.nextInt(medicineNames.length)];
            String medicineId = "MED" + String.format("%06d", random.nextInt(1000000));
            
            // 生成不良反应信息
            String reactionType = symptomNames[random.nextInt(symptomNames.length)];
            String severity = getRandomSeverity();
            LocalDateTime onsetTime = generateRandomDate(2020, 2024);
            LocalDateTime endTime = onsetTime.plusHours(random.nextInt(168)); // 最长一周
            String outcome = getRandomOutcome();
            
            // 生成医院信息
            String doctorName = generateRandomChineseName();
            String department = generateRandomDepartment();
            String hospital = generateRandomHospital();
            
            // 生成报告时间
            LocalDateTime reportTime = endTime.plusDays(random.nextInt(30));
            
            // 生成时间戳
            LocalDateTime createTime = reportTime.plusHours(random.nextInt(24));
            LocalDateTime updateTime = createTime.plusDays(random.nextInt(365));
            
            data.append(String.format("%d,%s,%s,%s,%d,%s,%.1f,%.1f,%.2f,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s\n",
                i, patientName, patientId, gender, age, birthDate, weight, height, bmi,
                medicineName, medicineId, reactionType, severity,
                onsetTime.format(dateTimeFormatter), endTime.format(dateTimeFormatter), outcome,
                doctorName, department, hospital, reportTime.format(dateTimeFormatter),
                createTime.format(dateTimeFormatter), updateTime.format(dateTimeFormatter)));
            
            if (i % 1000 == 0) {
                System.out.println("已生成ADR数据: " + i + "/" + count);
            }
        }
        
        writeToFile("adr_data_test.txt", data.toString());
    }
    
    /**
     * 生成ADRReaction数据
     */
    public static void generateADRReactionData(int count) throws IOException {
        StringBuilder data = new StringBuilder();
        data.append("id,adr_id,symptom_id,symptom_name,affected_organ,severity," +
                   "onset_time,description,is_serious,outcome,create_time,update_time\n");
        
        for (int i = 1; i <= count; i++) {
            Integer adrId = random.nextInt(1000000) + 1;
            Integer symptomId = random.nextInt(100000) + 1;
            String symptomName = symptomNames[random.nextInt(symptomNames.length)];
            String affectedOrgan = organSystems[random.nextInt(organSystems.length)];
            String severity = getRandomSeverity();
            LocalDateTime onsetTime = generateRandomDate(2020, 2024);
            String description = generateReactionDescription(symptomName);
            boolean isSerious = severity.equals("严重") || severity.equals("致命");
            String outcome = getRandomOutcome();
            
            LocalDateTime createTime = onsetTime.plusHours(random.nextInt(24));
            LocalDateTime updateTime = createTime.plusDays(random.nextInt(365));
            
            data.append(String.format("%d,%d,%d,%s,%s,%s,%s,%s,%s,%s,%s,%s\n",
                i, adrId, symptomId, symptomName, affectedOrgan, severity,
                onsetTime.format(dateTimeFormatter), description,
                isSerious ? "是" : "否", outcome,
                createTime.format(dateTimeFormatter), updateTime.format(dateTimeFormatter)));
            
            if (i % 1000 == 0) {
                System.out.println("已生成ADRReaction数据: " + i + "/" + count);
            }
        }
        
        writeToFile("adr_reaction_data_test.txt", data.toString());
    }
    
    /**
     * 生成ADRDrugRecord数据
     */
    public static void generateADRDrugRecordData(int count) throws IOException {
        StringBuilder data = new StringBuilder();
        data.append("id,adr_id,medicine_id,medicine_name,active_ingredient,total_dosage," +
                   "total_dosage_unit,begin_use,last_use,last_dosage,last_dosage_unit," +
                   "last_pre_dosage,dechallenge,rechallenge,freq,create_time,update_time\n");
        
        for (int i = 1; i <= count; i++) {
            Integer adrId = random.nextInt(1000000) + 1;
            String medicineId = "MED" + String.format("%06d", random.nextInt(1000000));
            String medicineName = medicineNames[random.nextInt(medicineNames.length)];
            String activeIngredient = activeIngredients[random.nextInt(activeIngredients.length)];
            Float totalDosage = 10 + random.nextFloat(990); // 10-1000mg
            String totalDosageUnit = getRandomDosageUnit();
            
            LocalDateTime beginUse = generateRandomDate(2020, 2024);
            LocalDateTime lastUse = beginUse.plusDays(random.nextInt(365));
            Float lastDosage = 1 + random.nextFloat(100); // 1-100mg
            String lastDosageUnit = getRandomDosageUnit();
            Float lastPreDosage = 0.5f + random.nextFloat(50); // 0.5-50mg
            
            String dechallenge = getRandomChallenge();
            String rechallenge = getRandomChallenge();
            String freq = getRandomFrequency();
            
            LocalDateTime createTime = lastUse.plusHours(random.nextInt(24));
            LocalDateTime updateTime = createTime.plusDays(random.nextInt(365));
            
            data.append(String.format("%d,%d,%s,%s,%s,%.2f,%s,%s,%s,%.2f,%s,%.2f,%s,%s,%s,%s,%s\n",
                i, adrId, medicineId, medicineName, activeIngredient, totalDosage, totalDosageUnit,
                beginUse.format(dateTimeFormatter), lastUse.format(dateTimeFormatter), 
                lastDosage, lastDosageUnit, lastPreDosage, dechallenge, rechallenge, freq,
                createTime.format(dateTimeFormatter), updateTime.format(dateTimeFormatter)));
            
            if (i % 1000 == 0) {
                System.out.println("已生成ADRDrugRecord数据: " + i + "/" + count);
            }
        }
        
        writeToFile("adr_drug_record_data_test.txt", data.toString());
    }
    
    /**
     * 生成ADRDrugRecordStatistics数据
     */
    public static void generateADRDrugRecordStatisticsData(int count) throws IOException {
        StringBuilder data = new StringBuilder();
        data.append("total_records,unique_adr_count,unique_medicine_count,currently_using_count,last_update_time\n");
        
        for (int i = 1; i <= count; i++) {
            Long totalRecords = (long) (1000000 + random.nextInt(500000)); // 100万-150万
            Long uniqueAdrCount = (long) (500000 + random.nextInt(300000)); // 50万-80万
            Long uniqueMedicineCount = (long) (10000 + random.nextInt(9000)); // 1万-1.9万
            Long currentlyUsingCount = (long) (300000 + random.nextInt(200000)); // 30万-50万
            LocalDateTime lastUpdateTime = generateRandomDate(2024, 2024);
            
            data.append(String.format("%d,%d,%d,%d,%s\n",
                totalRecords, uniqueAdrCount, uniqueMedicineCount, currentlyUsingCount,
                lastUpdateTime.format(dateTimeFormatter)));
            
            if (i % 1000 == 0) {
                System.out.println("已生成ADRDrugRecordStatistics数据: " + i + "/" + count);
            }
        }
        
        writeToFile("adr_drug_record_statistics_data_test.txt", data.toString());
    }
    
    // 辅助方法
    private static String generateRandomChineseName() {
        String lastName = lastNames[random.nextInt(lastNames.length)];
        String firstName = firstNames[random.nextInt(firstNames.length)];
        return lastName + firstName;
    }
    
    private static String generateRandomString(int minLen, int maxLen) {
        String chars = "abcdefghijklmnopqrstuvwxyz0123456789";
        int length = minLen + random.nextInt(maxLen - minLen + 1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
    
    private static LocalDateTime generateRandomDate(int startYear, int endYear) {
        int year = startYear + random.nextInt(endYear - startYear + 1);
        int month = 1 + random.nextInt(12);
        int day = 1 + random.nextInt(28);
        int hour = random.nextInt(24);
        int minute = random.nextInt(60);
        int second = random.nextInt(60);
        return LocalDateTime.of(year, month, day, hour, minute, second);
    }
    
    private static String generateBirthDate(int age) {
        int currentYear = 2024;
        int birthYear = currentYear - age;
        int month = 1 + random.nextInt(12);
        int day = 1 + random.nextInt(28);
        return String.format("%04d-%02d-%02d", birthYear, month, day);
    }
    
    private static String getRandomSeverity() {
        String[] severities = {"轻度", "中度", "重度", "严重", "致命"};
        // 加权随机：轻度30%, 中度40%, 重度20%, 严重9%, 致命1%
        int rand = random.nextInt(100);
        if (rand < 30) return "轻度";
        if (rand < 70) return "中度";
        if (rand < 90) return "重度";
        if (rand < 99) return "严重";
        return "致命";
    }
    
    private static String getRandomOutcome() {
        String[] outcomes = {
            "痊愈", "好转", "未好转", "恶化", "后遗症", "死亡", "未知", "正在恢复"
        };
        return outcomes[random.nextInt(outcomes.length)];
    }
    
    private static String generateRandomDepartment() {
        String[] departments = {
            "内科", "外科", "妇产科", "儿科", "急诊科", "皮肤科", "眼科",
            "耳鼻喉科", "口腔科", "骨科", "神经科", "心内科", "消化科",
            "呼吸科", "肾内科", "内分泌科", "肿瘤科", "精神科", "中医科"
        };
        return departments[random.nextInt(departments.length)];
    }
    
    private static String generateRandomHospital() {
        return "第" + (1 + random.nextInt(50)) + "人民医院";
    }
    
    private static String generateReactionDescription(String symptomName) {
        return "患者出现" + symptomName + "，症状持续数小时，伴有轻微不适";
    }
    
    private static String getRandomDosageUnit() {
        String[] units = {"mg", "g", "ml", "片", "粒", "胶囊", "注射液", "软膏"};
        return units[random.nextInt(units.length)];
    }
    
    private static String getRandomChallenge() {
        String[] challenges = {"肯定", "很可能", "可能", "不太可能", "未知"};
        return challenges[random.nextInt(challenges.length)];
    }
    
    private static String getRandomFrequency() {
        String[] frequencies = {
            "每日一次", "每日两次", "每日三次", "每日四次", "每周一次", "每周两次",
            "每周三次", "每两周一次", "每月一次", "必要时", "睡前", "饭前", "饭后"
        };
        return frequencies[random.nextInt(frequencies.length)];
    }
    
    private static void writeToFile(String filename, String content) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(content);
        }
        File file = new File(filename);
        long fileSizeInMB = file.length() / 1024 / 1024;
        System.out.println("已生成数据文件: " + filename + " (大小: " + fileSizeInMB + " MB, " + file.length() + " bytes)");
    }
    
    public static void main(String[] args) {
        try {
            // 先测试生成1000条数据
            int testCount = 1000;
            
            System.out.println("开始生成测试数据 (每种实体生成" + testCount + "条记录)...");
            
            System.out.println("正在生成User数据...");
            generateUserData(testCount);
            
            System.out.println("正在生成ADR数据...");
            generateADRData(testCount);
            
            System.out.println("正在生成ADRReaction数据...");
            generateADRReactionData(testCount);
            
            System.out.println("正在生成ADRDrugRecord数据...");
            generateADRDrugRecordData(testCount);
            
            System.out.println("正在生成ADRDrugRecordStatistics数据...");
            generateADRDrugRecordStatisticsData(testCount);
            
            System.out.println("测试数据文件生成完成！");
            System.out.println("如果您满意测试结果，可以修改DataGenerator.java中的数量为1000000来生成完整的百万级数据。");
            
        } catch (IOException e) {
            System.err.println("生成数据时出错: " + e.getMessage());
            e.printStackTrace();
        }
    }
}