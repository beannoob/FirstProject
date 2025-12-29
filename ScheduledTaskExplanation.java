import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Spring定时任务执行时机示例与说明
 */
@Component
public class ScheduledTaskExplanation {
    
    /**
     * 示例1：使用cron表达式每30分钟执行一次
     * 执行时机：每小时的0分和30分执行，与程序启动时间无关
     * 例如：如果程序在9:15启动，第一次执行会在9:30，然后10:00，10:30，以此类推
     */
    @Scheduled(cron = "0 */30 * * * ?")
    public void cron30Minutes() {
        System.out.println("使用cron表达式每30分钟执行一次");
    }
    
    /**
     * 示例2：使用fixedRate每30分钟执行一次
     * 执行时机：从程序启动时开始计时，立即执行第一次，然后每隔30分钟执行一次
     * 例如：如果程序在9:15启动，第一次执行在9:15，然后9:45，10:15，以此类推
     */
    @Scheduled(fixedRate = 30 * 60 * 1000) // 30分钟的毫秒数
    public void fixedRate30Minutes() {
        System.out.println("使用fixedRate每30分钟执行一次");
    }
    
    /**
     * 示例3：使用fixedRate和initialDelay每30分钟执行一次
     * 执行时机：程序启动后延迟30分钟执行第一次，然后每隔30分钟执行一次
     * 例如：如果程序在9:15启动，第一次执行在9:45，然后10:15，10:45，以此类推
     */
    @Scheduled(fixedRate = 30 * 60 * 1000, initialDelay = 30 * 60 * 1000)
    public void fixedRateWithDelay30Minutes() {
        System.out.println("使用fixedRate和initialDelay每30分钟执行一次");
    }
    
    /**
     * 示例4：使用fixedDelay每30分钟执行一次
     * 执行时机：程序启动时立即执行第一次，每次执行完成后等待30分钟再执行下一次
     * 注意：如果任务执行时间超过30分钟，下一次会在任务完成后立即执行
     */
    @Scheduled(fixedDelay = 30 * 60 * 1000)
    public void fixedDelay30Minutes() {
        System.out.println("使用fixedDelay每30分钟执行一次");
    }
}