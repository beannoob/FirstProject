import org.flywaydb.core.Flyway;

public class FlywayRepair {
    public static void main(String[] args) {
        System.out.println("开始修复Flyway schema history...");
        
        Flyway flyway = Flyway.configure()
                .dataSource("jdbc:mysql://192.168.115.1:3306/medicine?useSSL=false&serverTimezone=UTC&characterEncoding=utf8&allowPublicKeyRetrieval=true", 
                           "user", "root")
                .schemas("medicine")
                .locations("classpath:db/migration")
                .load();

        try {
            System.out.println("执行repair操作...");
            flyway.repair();
            System.out.println("Flyway repair成功完成！");
        } catch (Exception e) {
            System.err.println("Flyway repair失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}