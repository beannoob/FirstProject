import org.example.service.ADRDrugReactionStatisticsService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * 测试药品-不良反应关联统计的进度显示功能
 */
public class TestStatisticsProgress {
    public static void main(String[] args) {
        // 加载Spring配置文件
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        // 获取统计服务实例
        ADRDrugReactionStatisticsService statisticsService = context.getBean(ADRDrugReactionStatisticsService.class);
        
        // 执行统计任务（带进度显示）
        statisticsService.executeStatistics();
    }
}