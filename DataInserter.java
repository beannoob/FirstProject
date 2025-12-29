import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 独立的数据插入工具
 * 直接连接数据库并批量插入CSV数据
 */
public class DataInserter {

    // 数据库连接配置（根据您的db_config.conf修改）
    private static final String DB_URL = "jdbc:mysql://localhost:3306/enterprise_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password_here"; // 请修改为实际密码
    
    // CSV文件配置
    private static final String USER_CSV_FILE = "user_entity_final_million.txt";
    private static final String ADR_CSV_FILE = "adr_data_million.txt";
    private static final String ADR_REACTION_CSV_FILE = "adr_reaction_data_million.txt";
    private static final String ADR_DRUG_RECORD_CSV_FILE = "adr_drug_record_data_million.txt";
    private static final String ADR_DRUG_RECORD_STATISTICS_CSV_FILE = "adr_drug_record_statistics_data_million.txt";
    
    // 批量插入大小
    private static final int BATCH_SIZE = 1000;
    
    public static void main(String[] args) {
        try {
            System.out.println("=== 数据插入工具启动 ===");
            
            // 测试数据库连接
            if (!testConnection()) {
                System.err.println("数据库连接失败，请检查配置");
                return;
            }
            
            // 选择要插入的数据类型
            String action = args.length > 0 ? args[0] : "user";
            
            switch (action.toLowerCase()) {
                case "user":
                    insertUserData();
                    break;
                case "adr":
                    insertADRData();
                    break;
                case "all":
                    insertAllData();
                    break;
                default:
                    showUsage();
            }
            
        } catch (Exception e) {
            System.err.println("插入失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void showUsage() {
        System.out.println("使用方法:");
        System.out.println("java DataInserter user    - 插入用户数据");
        System.out.println("java DataInserter adr     - 插入ADR数据");
        System.out.println("java DataInserter all     - 插入所有数据");
    }
    
    private static boolean testConnection() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            System.out.println("✓ 数据库连接成功");
            return true;
        } catch (SQLException e) {
            System.err.println("✗ 数据库连接失败: " + e.getMessage());
            return false;
        }
    }
    
    private static void insertUserData() {
        System.out.println("开始插入用户数据...");
        insertUserCSV(USER_CSV_FILE, "users");
    }
    
    private static void insertADRData() {
        System.out.println("开始插入ADR数据...");
        insertADRCSV(ADR_CSV_FILE, "mc_adr");
    }
    
    private static void insertAllData() {
        System.out.println("开始插入所有数据...");
        insertUserData();
        insertADRData();
        // 可以继续添加其他数据插入逻辑
    }
    
    /**
     * 插入用户CSV数据
     */
    private static void insertUserCSV(String csvFile, String tableName) {
        String sql = "INSERT INTO " + tableName + 
                    " (name, email, phone, password, created_at, updated_at, deleted) VALUES " +
                    "(?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             BufferedReader reader = new BufferedReader(new FileReader(csvFile));
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            conn.setAutoCommit(false);
            String line;
            boolean isFirstLine = true;
            int count = 0;
            int batchCount = 0;
            
            while ((line = reader.readLine()) != null) {
                // 跳过标题行
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                String[] fields = parseCsvLine(line);
                if (fields.length < 8) {
                    continue;
                }
                
                try {
                    stmt.setString(1, fields[1]); // name
                    stmt.setString(2, fields[2]); // email
                    stmt.setString(3, fields[3]); // phone
                    stmt.setString(4, fields[4]); // password
                    stmt.setTimestamp(5, java.sql.Timestamp.valueOf(fields[5])); // created_at
                    stmt.setTimestamp(6, java.sql.Timestamp.valueOf(fields[6])); // updated_at
                    stmt.setBoolean(7, Boolean.parseBoolean(fields[7])); // deleted
                    
                    stmt.addBatch();
                    batchCount++;
                    count++;
                    
                    if (batchCount >= BATCH_SIZE) {
                        stmt.executeBatch();
                        conn.commit();
                        System.out.println("已插入 " + count + " 条记录");
                        batchCount = 0;
                    }
                    
                } catch (Exception e) {
                    System.err.println("跳过无效行: " + line);
                }
            }
            
            // 执行剩余的批次
            if (batchCount > 0) {
                stmt.executeBatch();
                conn.commit();
            }
            
            System.out.println("用户数据插入完成，共插入 " + count + " 条记录");
            
        } catch (Exception e) {
            System.err.println("插入用户数据失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * 插入ADR CSV数据
     */
    private static void insertADRCSV(String csvFile, String tableName) {
        String sql = "INSERT INTO " + tableName + 
                    " (patient_name, patient_id, gender, age, birth_date, height, weight, bmi, " +
                    "medicine_name, medicine_id, reaction_desc, reaction_severity, reaction_date, " +
                    "resolution_date, outcome, doctor_name, department, hospital_name, " +
                    "created_at, updated_at) VALUES " +
                    "(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             BufferedReader reader = new BufferedReader(new FileReader(csvFile));
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            conn.setAutoCommit(false);
            String line;
            boolean isFirstLine = true;
            int count = 0;
            int batchCount = 0;
            
            while ((line = reader.readLine()) != null) {
                // 跳过标题行
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                String[] fields = parseCsvLine(line);
                if (fields.length < 20) {
                    continue;
                }
                
                try {
                    // 根据ADR数据格式解析
                    stmt.setString(1, fields[1]); // patient_name
                    stmt.setString(2, fields[2]); // patient_id
                    stmt.setString(3, fields[3]); // gender
                    stmt.setInt(4, Integer.parseInt(fields[4])); // age
                    stmt.setDate(5, java.sql.Date.valueOf(fields[5])); // birth_date
                    stmt.setDouble(6, Double.parseDouble(fields[6])); // height
                    stmt.setDouble(7, Double.parseDouble(fields[7])); // weight
                    stmt.setDouble(8, Double.parseDouble(fields[8])); // bmi
                    stmt.setString(9, fields[9]); // medicine_name
                    stmt.setString(10, fields[10]); // medicine_id
                    stmt.setString(11, fields[11]); // reaction_desc
                    stmt.setString(12, fields[12]); // reaction_severity
                    stmt.setTimestamp(13, java.sql.Timestamp.valueOf(fields[13])); // reaction_date
                    stmt.setTimestamp(14, java.sql.Timestamp.valueOf(fields[14])); // resolution_date
                    stmt.setString(15, fields[15]); // outcome
                    stmt.setString(16, fields[16]); // doctor_name
                    stmt.setString(17, fields[17]); // department
                    stmt.setString(18, fields[18]); // hospital_name
                    stmt.setTimestamp(19, java.sql.Timestamp.valueOf(fields[19])); // created_at
                    stmt.setTimestamp(20, java.sql.Timestamp.valueOf(fields[20])); // updated_at
                    
                    stmt.addBatch();
                    batchCount++;
                    count++;
                    
                    if (batchCount >= BATCH_SIZE) {
                        stmt.executeBatch();
                        conn.commit();
                        System.out.println("已插入 " + count + " 条ADR记录");
                        batchCount = 0;
                    }
                    
                } catch (Exception e) {
                    System.err.println("跳过无效ADR行: " + line);
                }
            }
            
            // 执行剩余的批次
            if (batchCount > 0) {
                stmt.executeBatch();
                conn.commit();
            }
            
            System.out.println("ADR数据插入完成，共插入 " + count + " 条记录");
            
        } catch (Exception e) {
            System.err.println("插入ADR数据失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * 解析CSV行
     */
    private static String[] parseCsvLine(String line) {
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
        
        fields.add(currentField.toString().trim());
        return fields.toArray(new String[0]);
    }
}