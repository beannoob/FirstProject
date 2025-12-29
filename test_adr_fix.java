import org.example.service.BatchDataInsertService;
import org.example.entity.ADR.ADR;

/**
 * 测试ADR数据解析修复效果
 */
public class test_adr_fix {
    public static void main(String[] args) {
        // 创建服务实例（简化版本）
        BatchDataInsertService service = new BatchDataInsertService();
        
        // 测试数据行 - 使用实际的CSV数据格式
        String testLine1 = "1,123456,张三,1990-05-15,男,轻度,1;2,药物A;药物B,器官1;器官2,反应类型1;反应类型2,报告时间1;报告时间2,报告类型1;报告类型2,创建时间1,更新时间1,额外字段1,额外字段2,症状描述1,报告时间信息1,严重程度1";
        
        String testLine2 = "2,789012,李四,1985-03-20,女,重度,3;4,药物C;药物D,器官3;器官4,反应类型3;反应类型4,报告时间3;报告时间4,报告类型3;报告类型4,创建时间3,更新时间3";
        
        String testLine3 = "3,345678,王五,1978-12-10,男";
        
        System.out.println("=== 测试ADR数据解析修复效果 ===\n");
        
        // 反射调用parseADRFromCsvLine方法
        try {
            java.lang.reflect.Method method = BatchDataInsertService.class.getDeclaredMethod("parseADRFromCsvLine", String.class);
            method.setAccessible(true);
            
            System.out.println("测试数据行 1 (22个字段):");
            ADR result1 = (ADR) method.invoke(service, testLine1);
            if (result1 != null) {
                System.out.println("✅ 解析成功: patientId=" + result1.getPatientId() + 
                                 ", name=" + result1.getPatientName() + 
                                 ", birth=" + result1.getPatientBirth() + 
                                 ", gender=" + result1.getPatientGender());
            } else {
                System.out.println("❌ 解析失败");
            }
            
            System.out.println("\n测试数据行 2 (18个字段):");
            ADR result2 = (ADR) method.invoke(service, testLine2);
            if (result2 != null) {
                System.out.println("✅ 解析成功: patientId=" + result2.getPatientId() + 
                                 ", name=" + result2.getPatientName() + 
                                 ", birth=" + result2.getPatientBirth() + 
                                 ", gender=" + result2.getPatientGender());
            } else {
                System.out.println("❌ 解析失败");
            }
            
            System.out.println("\n测试数据行 3 (字段不足):");
            ADR result3 = (ADR) method.invoke(service, testLine3);
            if (result3 != null) {
                System.out.println("✅ 解析成功: patientId=" + result3.getPatientId() + 
                                 ", name=" + result3.getPatientName());
            } else {
                System.out.println("❌ 解析失败 (预期行为)");
            }
            
        } catch (Exception e) {
            System.err.println("测试过程中出现异常: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("\n=== 测试完成 ===");
    }
}