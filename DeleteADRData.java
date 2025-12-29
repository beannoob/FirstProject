import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

/**
 * 删除mc_adr和mc_adr_reaction表所有数据的Java程序
 */
public class DeleteADRData {
    public static void main(String[] args) {
        // 数据库连接信息
        String url = "jdbc:mysql://localhost:3306/enterprise_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        String username = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, username, password);
             Statement stmt = conn.createStatement()) {

            System.out.println("正在连接数据库...");

            // 方法1：使用级联删除（推荐）
            String deleteSQL = "DELETE FROM mc_adr";
            int rowsAffected = stmt.executeUpdate(deleteSQL);
            System.out.println("成功删除mc_adr表中的 " + rowsAffected + " 条记录");

            // 验证删除结果
            ResultSet rs1 = stmt.executeQuery("SELECT COUNT(*) AS adr_count FROM mc_adr");
            if (rs1.next()) {
                System.out.println("mc_adr表剩余记录数: " + rs1.getInt("adr_count"));
            }

            ResultSet rs2 = stmt.executeQuery("SELECT COUNT(*) AS adr_reaction_count FROM mc_adr_reaction");
            if (rs2.next()) {
                System.out.println("mc_adr_reaction表剩余记录数: " + rs2.getInt("adr_reaction_count"));
            }

            System.out.println("删除操作完成!");

        } catch (Exception e) {
            System.err.println("删除操作失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}