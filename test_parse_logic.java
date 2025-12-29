import org.example.service.BatchDataInsertService;
import org.example.entity.ADR.ADR;
import java.lang.reflect.Method;
import java.io.*;
import java.util.*;

public class test_parse_logic {
    public static void main(String[] args) {
        System.out.println("=== 测试ADR数据解析逻辑 ===");
        
        try {
            // 创建服务实例
            BatchDataInsertService service = new BatchDataInsertService();
            
            // 读取CSV文件的一行数据
            String csvFile = "adr_entity_final_million.txt";
            try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
                String line;
                int lineCount = 0;
                int successCount = 0;
                int errorCount = 0;
                
                // 跳过标题行
                br.readLine();
                
                // 测试前10行数据
                while ((line = br.readLine()) != null && lineCount < 10) {
                    lineCount++;
                    System.out.println("测试第 " + lineCount + " 行数据...");
                    System.out.println("原始数据: " + line);
                    
                    try {
                        // 使用反射调用私有方法
                        Method parseMethod = BatchDataInsertService.class.getDeclaredMethod("parseADRFromCsvLine", String.class);
                        parseMethod.setAccessible(true);
                        
                        ADR adr = (ADR) parseMethod.invoke(service, line);
                        
                        if (adr != null) {
                            successCount++;
                            System.out.println("解析成功！");
                            System.out.println("  患者ID: " + adr.getPatientId());
                            System.out.println("  患者姓名: " + adr.getPatientName());
                            System.out.println("  出生日期: " + adr.getPatientBirth());
                            System.out.println("  性别: " + adr.getPatientGender());
                            System.out.println("  转归结果: " + adr.getOutcome());
                            System.out.println("  报告类型: " + adr.getAdrReportTypes());
                        } else {
                            errorCount++;
                            System.out.println("解析失败: 返回的对象为空");
                        }
                    } catch (Exception e) {
                        errorCount++;
                        System.out.println("解析失败: " + e.getMessage());
                        e.printStackTrace();
                    }
                    
                    System.out.println("----------------------------------------");
                }
                
                System.out.println("=== 测试结果汇总 ===");
                System.out.println("总测试行数: " + lineCount);
                System.out.println("成功解析: " + successCount);
                System.out.println("解析失败: " + errorCount);
                System.out.println("成功率: " + (successCount * 100.0 / lineCount) + "%");
            }
            
        } catch (Exception e) {
            System.out.println("测试执行失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}