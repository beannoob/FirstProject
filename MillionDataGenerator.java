import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MillionDataGenerator {
    private static final Random random = new Random();
    private static final String[] firstNames = {"王","李","张","刘","陈","杨","黄","赵","吴","周","徐","孙","马","朱","胡","郭","林","何","高","梁","罗","郑","宋","谢","唐","韩","曹","许","邓","萧","曾","彭","吕","苏","卢","蒋","蔡","贾","丁","魏","薛","叶","阎","余","潘","杜","戴","夏","锺","汪","田","任","姜","范","方","石","姚","谭","廖","邹","熊","金","陆","郝","孔","白","崔","康","毛","邱","秦","江","史","顾","侯","邵","孟","龙","万","段","漕","钱","汤","尹","黎","易","常","武","乔","贺","赖","龚","文","庞","樊","兰","殷","施","陶","洪","翟","安","欣","颜","映","翠","恭","嘉","芝","宇","平","原","乐","彩","春","菊","兰","凤","洁","梅","琳","素","云","莲","环","芳","洁","莺","媛","艳","瑞","珍","素","菲","寒","香","碧","青","燕","秋","玉","红","纹","静","慧","巧","美","娜","静","淑","惠","珠","翠","雅","芝","玉","萍","红","娥","玲","芬","芳","燕","彩","春","菊","兰","凤","洁","梅","琳","素","云","莲","环","芳","洁","莺","媛","艳","瑞","珍","素","菲","寒","香","碧","青","燕","秋","玉","红","纹","静","慧","巧","美","娜"};
    private static final String[] lastNames = {"伟","芳","娜","秀英","敏","静","丽","强","磊","军","洋","勇","艳","杰","娟","涛","明","超","秀兰","霞","平","刚","桂英","建华","志强","娜","敏","杰","鹏","斌","雨涵","诗涵","梓涵","思源","浩然","子涵","天宇","建军","雨萱","雅文","建国","志华","志强","建军","国华","志强","志强"};
    private static final String[] cities = {"北京市","上海市","广州市","深圳市","杭州市","南京市","苏州市","无锡市","常州市","镇江市","南通市","扬州市","盐城市","徐州市","淮安市","连云港市","宿迁市","泰州市","西安市","宝鸡市","咸阳市","铜川市","渭南市","延安市","榆林市","汉中市","安康市","商洛市","太原市","大同市","阳泉市","长治市","晋城市","朔州市","晋中市","运城市","忻州市","临汾市","吕梁市","沈阳市","大连市","鞍山市","抚顺市","本溪市","丹东市","锦州市","营口市","阜新市","辽阳市","盘锦市","铁岭市","朝阳市","葫芦岛市","长春市","吉林市","四平市","辽源市","通化市","白山市","松原市","白城市","延边朝鲜族自治州","哈尔滨市","齐齐哈尔市","鸡西市","鹤岗市","双鸭山市","大庆市","伊春市","佳木斯市","七台河市","牡丹江市","黑河市","绥化市","大兴安岭地区"};
    private static final String[] streets = {"中山路","解放路","人民路","建设路","文化路","教育路","商业街","金融街","科技路","发展路","和平路","友谊路","团结路","胜利路","建国路","民主路","自由路","光明路","新华路","永新路"};
    private static final String[] medicineNames = {"阿司匹林肠溶片","对乙酰氨基酚片","布洛芬缓释胶囊","阿奇霉素片","头孢拉定胶囊","阿莫西林胶囊","左氧氟沙星片","氨茶碱注射液","氢氯噻嗪片","硝苯地平缓释片","美托洛尔片","格列齐特片","瑞舒伐他汀钙片","辛伐他汀片","阿托伐他汀钙片","二甲双胍缓释片","胰岛素注射液","华法林钠片","硝酸甘油片","缬沙坦胶囊","氟康唑片","酮康唑乳膏","地塞米松软膏","氢化可的松软膏","替硝唑片","甲硝唑片","非洛地平缓释片","尼群地平片","氯吡格雷片"};
    private static final String[] reactionTypes = {"发热","头痛","头晕","恶心","呕吐","腹痛","腹泻","皮疹","药物性皮炎","剥脱性皮炎","白细胞减少","血小板减少","肝功能异常","肾功能异常","血压升高","血糖异常","胸闷","气促","心悸","耳鸣","视力模糊","失眠","便秘","口干","食欲不振","寒战"};
    private static final String[] severities = {"轻度","中度","重度","严重"};
    private static final String[] outcomes = {"痊愈","好转","正在恢复","未好转","恶化","后遗症","死亡","未知"};
    private static final String[] departments = {"内科","外科","儿科","妇产科","骨科","神经科","心内科","急诊科","皮肤科","眼科","耳鼻喉科","口腔科","精神科","肿瘤科","肾内科","内分泌科","消化科","呼吸科","中医科"};
    private static final String[] hospitals = {"第1人民医院","第2人民医院","第3人民医院","第4人民医院","第5人民医院","第6人民医院","第7人民医院","第8人民医院","第9人民医院","第10人民医院","第11人民医院","第12人民医院","第13人民医院","第14人民医院","第15人民医院","第16人民医院","第17人民医院","第18人民医院","第19人民医院","第20人民医院","第21人民医院","第22人民医院","第23人民医院","第24人民医院","第25人民医院","第26人民医院","第27人民医院","第28人民医院","第29人民医院","第30人民医院","第31人民医院","第32人民医院","第33人民医院","第34人民医院","第35人民医院","第36人民医院","第37人民医院","第38人民医院","第39人民医院","第40人民医院","第41人民医院","第42人民医院","第43人民医院","第44人民医院","第45人民医院","第46人民医院","第47人民医院","第48人民医院","第49人民医院","第50人民医院"};
    private static final String[] symptomNames = {"发热","头痛","头晕","恶心","呕吐","腹痛","腹泻","皮疹","药物性皮炎","剥脱性皮炎","白细胞减少","血小板减少","肝功能异常","肾功能异常","血压升高","血糖异常","胸闷","气促","心悸","耳鸣","视力模糊","失眠","便秘","口干","食欲不振","寒战"};
    private static final String[] organNames = {"肝脏","肾脏","心脏","胃","肠道","肺","皮肤","神经系统","造血系统","消化系统","呼吸系统","循环系统","内分泌系统","免疫系统","泌尿系统","生殖系统","运动系统","感觉系统"};
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter datetimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final int BATCH_SIZE = 10000;
    
    public static void main(String[] args) {
        System.out.println("开始生成百万级数据文件...");
        
        ExecutorService executor = Executors.newFixedThreadPool(5);
        
        CompletableFuture<Void> userFuture = CompletableFuture.runAsync(() -> {
            try {
                generateUserData(1000000);
                System.out.println("User数据生成完成!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, executor);
        
        CompletableFuture<Void> adrFuture = CompletableFuture.runAsync(() -> {
            try {
                generateADRData(1000000);
                System.out.println("ADR数据生成完成!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, executor);
        
        CompletableFuture<Void> adrReactionFuture = CompletableFuture.runAsync(() -> {
            try {
                generateADRReactionData(1000000);
                System.out.println("ADRReaction数据生成完成!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, executor);
        
        CompletableFuture<Void> adrDrugRecordFuture = CompletableFuture.runAsync(() -> {
            try {
                generateADRDrugRecordData(1000000);
                System.out.println("ADRDrugRecord数据生成完成!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, executor);
        
        CompletableFuture<Void> adrDrugRecordStatisticsFuture = CompletableFuture.runAsync(() -> {
            try {
                generateADRDrugRecordStatisticsData(1000000);
                System.out.println("ADRDrugRecordStatistics数据生成完成!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, executor);
        
        CompletableFuture.allOf(userFuture, adrFuture, adrReactionFuture, adrDrugRecordFuture, adrDrugRecordStatisticsFuture)
            .thenRun(() -> {
                System.out.println("所有百万级数据文件生成完成！");
                executor.shutdown();
            });
    }
    
    private static void generateUserData(int totalCount) throws IOException {
        System.out.println("生成User百万数据文件...");
        try (PrintWriter writer = new PrintWriter(new FileWriter("user_data_million.txt"))) {
            writer.println("id,name,email,phone,password,age,gender,address,create_time,update_time");
            
            for (int i = 0; i < totalCount; i++) {
                if (i % BATCH_SIZE == 0) {
                    System.out.println("User数据进度: " + i + "/" + totalCount);
                }
                
                long id = i + 1;
                String name = generateName();
                String email = generateEmail(name);
                String phone = generatePhone();
                String password = generatePassword();
                int age = random.nextInt(80) + 18;
                String gender = random.nextBoolean() ? "男" : "女";
                String address = generateAddress();
                LocalDateTime createTime = generateRandomDateTime(2020, 2024);
                LocalDateTime updateTime = createTime.plusDays(random.nextInt(365));
                
                writer.println(String.format("%d,%s,%s,%s,%s,%d,%s,%s,%s,%s",
                    id, name, email, phone, password, age, gender, address,
                    createTime.format(datetimeFormatter), updateTime.format(datetimeFormatter)));
            }
        }
    }
    
    private static void generateADRData(int totalCount) throws IOException {
        System.out.println("生成ADR百万数据文件...");
        try (PrintWriter writer = new PrintWriter(new FileWriter("adr_data_million.txt"))) {
            writer.println("id,patient_name,patient_id,gender,age,birth_date,weight,height,bmi,medicine_name,medicine_id,reaction_type,severity,onset_time,end_time,outcome,doctor_name,department,hospital,report_time,create_time,update_time");
            
            for (int i = 0; i < totalCount; i++) {
                if (i % BATCH_SIZE == 0) {
                    System.out.println("ADR数据进度: " + i + "/" + totalCount);
                }
                
                long id = i + 1;
                String patientName = generateName();
                String patientId = String.format("%08d", random.nextInt(100000000));
                String gender = random.nextBoolean() ? "男" : "女";
                int age = random.nextInt(85) + 15;
                LocalDate birthDate = LocalDate.of(1940 + random.nextInt(85), random.nextInt(12) + 1, random.nextInt(28) + 1);
                double weight = Math.round((random.nextDouble() * 70 + 30) * 10.0) / 10.0;
                double height = Math.round((random.nextDouble() * 80 + 120) * 10.0) / 10.0;
                double bmi = Math.round((weight / ((height / 100) * (height / 100))) * 100.0) / 100.0;
                String medicineName = medicineNames[random.nextInt(medicineNames.length)];
                String medicineId = String.format("MED%d", random.nextInt(999999));
                String reactionType = reactionTypes[random.nextInt(reactionTypes.length)];
                String severity = severities[random.nextInt(severities.length)];
                LocalDateTime onsetTime = generateRandomDateTime(2020, 2024);
                LocalDateTime endTime = onsetTime.plusHours(random.nextInt(168) + 1);
                String outcome = outcomes[random.nextInt(outcomes.length)];
                String doctorName = generateName();
                String department = departments[random.nextInt(departments.length)];
                String hospital = hospitals[random.nextInt(hospitals.length)];
                LocalDateTime reportTime = endTime.plusDays(random.nextInt(30) + 1);
                LocalDateTime createTime = reportTime.plusDays(random.nextInt(10));
                LocalDateTime updateTime = createTime.plusDays(random.nextInt(365));
                
                writer.println(String.format("%d,%s,%s,%s,%d,%s,%.1f,%.1f,%.2f,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s",
                    id, patientName, patientId, gender, age, birthDate.format(dateFormatter),
                    weight, height, bmi, medicineName, medicineId, reactionType, severity,
                    onsetTime.format(datetimeFormatter), endTime.format(datetimeFormatter),
                    outcome, doctorName, department, hospital,
                    reportTime.format(datetimeFormatter), createTime.format(datetimeFormatter),
                    updateTime.format(datetimeFormatter)));
            }
        }
    }
    
    private static void generateADRReactionData(int totalCount) throws IOException {
        System.out.println("生成ADRReaction百万数据文件...");
        try (PrintWriter writer = new PrintWriter(new FileWriter("adr_reaction_data_million.txt"))) {
            writer.println("id,adr_id,symptom_id,symptom_name,organ_system_name,description,severity,onset_time,duration_hours,outcome,create_time,update_time");
            
            for (int i = 0; i < totalCount; i++) {
                if (i % BATCH_SIZE == 0) {
                    System.out.println("ADRReaction数据进度: " + i + "/" + totalCount);
                }
                
                long id = i + 1;
                long adrId = random.nextInt(1000000) + 1;
                String symptomId = String.format("SYM%06d", random.nextInt(999999));
                String symptomName = symptomNames[random.nextInt(symptomNames.length)];
                String organSystemName = organNames[random.nextInt(organNames.length)];
                String description = "患者在服用药物后出现" + symptomName + "症状，累及" + organSystemName;
                String severity = severities[random.nextInt(severities.length)];
                LocalDateTime onsetTime = generateRandomDateTime(2020, 2024);
                int durationHours = random.nextInt(720) + 1;
                String outcome = outcomes[random.nextInt(outcomes.length)];
                LocalDateTime createTime = onsetTime.plusDays(random.nextInt(30));
                LocalDateTime updateTime = createTime.plusDays(random.nextInt(365));
                
                writer.println(String.format("%d,%d,%s,%s,%s,%s,%s,%s,%d,%s,%s,%s",
                    id, adrId, symptomId, symptomName, organSystemName, description, severity,
                    onsetTime.format(datetimeFormatter), durationHours, outcome,
                    createTime.format(datetimeFormatter), updateTime.format(datetimeFormatter)));
            }
        }
    }
    
    private static void generateADRDrugRecordData(int totalCount) throws IOException {
        System.out.println("生成ADRDrugRecord百万数据文件...");
        try (PrintWriter writer = new PrintWriter(new FileWriter("adr_drug_record_data_million.txt"))) {
            writer.println("id,adr_id,medicine_id,medicine_name,active_ingredient,total_dosage,dosage_unit,administration_route,frequency,duration_days,start_date,end_date,prescribing_doctor,department,hospital,indication,create_time,update_time");
            
            for (int i = 0; i < totalCount; i++) {
                if (i % BATCH_SIZE == 0) {
                    System.out.println("ADRDrugRecord数据进度: " + i + "/" + totalCount);
                }
                
                long id = i + 1;
                long adrId = random.nextInt(1000000) + 1;
                String medicineId = String.format("MED%d", random.nextInt(999999));
                String medicineName = medicineNames[random.nextInt(medicineNames.length)];
                String activeIngredient = "活性成分" + (i % 100);
                double totalDosage = Math.round((random.nextDouble() * 500 + 10) * 100.0) / 100.0;
                String dosageUnit = random.nextBoolean() ? "mg" : "g";
                String administrationRoute = random.nextBoolean() ? "口服" : "静脉注射";
                String frequency = random.nextBoolean() ? "每日一次" : "每日三次";
                int durationDays = random.nextInt(90) + 1;
                LocalDate startDate = LocalDate.of(2020 + random.nextInt(5), random.nextInt(12) + 1, random.nextInt(28) + 1);
                LocalDate endDate = startDate.plusDays(durationDays);
                String prescribingDoctor = generateName();
                String department = departments[random.nextInt(departments.length)];
                String hospital = hospitals[random.nextInt(hospitals.length)];
                String indication = "治疗" + symptomNames[random.nextInt(symptomNames.length)];
                LocalDateTime createTime = LocalDateTime.now().minusDays(random.nextInt(365));
                LocalDateTime updateTime = createTime.plusDays(random.nextInt(30));
                
                writer.println(String.format("%d,%d,%s,%s,%s,%.2f,%s,%s,%s,%d,%s,%s,%s,%s,%s,%s,%s,%s",
                    id, adrId, medicineId, medicineName, activeIngredient, totalDosage, dosageUnit,
                    administrationRoute, frequency, durationDays, startDate.format(dateFormatter),
                    endDate.format(dateFormatter), prescribingDoctor, department, hospital, indication,
                    createTime.format(datetimeFormatter), updateTime.format(datetimeFormatter)));
            }
        }
    }
    
    private static void generateADRDrugRecordStatisticsData(int totalCount) throws IOException {
        System.out.println("生成ADRDrugRecordStatistics百万数据文件...");
        try (PrintWriter writer = new PrintWriter(new FileWriter("adr_drug_record_statistics_data_million.txt"))) {
            writer.println("id,total_records,unique_adr_count,unique_medicine_count,currently_using_count,last_update_time");
            
            for (int i = 0; i < totalCount; i++) {
                if (i % BATCH_SIZE == 0) {
                    System.out.println("ADRDrugRecordStatistics数据进度: " + i + "/" + totalCount);
                }
                
                long id = i + 1;
                int totalRecords = random.nextInt(10000) + 1000;
                int uniqueAdrCount = random.nextInt(5000) + 500;
                int uniqueMedicineCount = random.nextInt(1000) + 100;
                int currentlyUsingCount = random.nextInt(5000) + 500;
                LocalDateTime lastUpdateTime = generateRandomDateTime(2020, 2024);
                
                writer.println(String.format("%d,%d,%d,%d,%d,%s",
                    id, totalRecords, uniqueAdrCount, uniqueMedicineCount, currentlyUsingCount,
                    lastUpdateTime.format(datetimeFormatter)));
            }
        }
    }
    
    private static String generateName() {
        return firstNames[random.nextInt(firstNames.length)] + lastNames[random.nextInt(lastNames.length)];
    }
    
    private static String generateEmail(String name) {
        String[] domains = {"@gmail.com", "@126.com", "@163.com", "@qq.com", "@foxmail.com", "@sina.com", "@tom.com", "@etang.com", "@yahoo.com.cn", "@live.com", "@msn.com", "@sohu.com", "@yeah.net", "@mail.com"};
        return name.toLowerCase() + random.nextInt(999999) + domains[random.nextInt(domains.length)];
    }
    
    private static String generatePhone() {
        return String.format("1%d%d%d%d%d%d%d%d%d", 
            random.nextInt(9) + 1, random.nextInt(10), random.nextInt(10), 
            random.nextInt(10), random.nextInt(10), random.nextInt(10), 
            random.nextInt(10), random.nextInt(10), random.nextInt(10));
    }
    
    private static String generatePassword() {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < random.nextInt(5) + 8; i++) {
            password.append(chars.charAt(random.nextInt(chars.length())));
        }
        return password.toString();
    }
    
    private static String generateAddress() {
        return cities[random.nextInt(cities.length)] + 
               streets[random.nextInt(streets.length)] + 
               (random.nextInt(999) + 1) + "号";
    }
    
    private static LocalDateTime generateRandomDateTime(int startYear, int endYear) {
        int year = random.nextInt(endYear - startYear + 1) + startYear;
        int month = random.nextInt(12) + 1;
        int day = random.nextInt(28) + 1;
        int hour = random.nextInt(24);
        int minute = random.nextInt(60);
        int second = random.nextInt(60);
        return LocalDateTime.of(year, month, day, hour, minute, second);
    }
}