package org.example.service.batchinsert;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 批量插入服务抽象基类
 * 提供批量插入的通用实现
 *
 * @param <T> 数据实体类型
 */
public abstract class AbstractBatchInsertService<T> implements BatchInsertService<T> {

    // 日志记录器
    private static final Logger logger = LoggerFactory.getLogger(AbstractBatchInsertService.class);

    // 结果统计内部类
    public static class InsertResult {
        private int totalCount;
        private int successCount;
        private int failCount;
        private int errorCount;
        private String errorMessage;
        private LocalDateTime startTime;
        private LocalDateTime endTime;

        // 无参构造函数
        public InsertResult() {
        }

        public InsertResult(int totalCount, int successCount, int failCount) {
            this.totalCount = totalCount;
            this.successCount = successCount;
            this.failCount = failCount;
        }

        // Getters and Setters
        public int getTotalCount() { return totalCount; }
        public void setTotalCount(int totalCount) { this.totalCount = totalCount; }
        public int getSuccessCount() { return successCount; }
        public void setSuccessCount(int successCount) { this.successCount = successCount; }
        public int getFailCount() { return failCount; }
        public void setFailCount(int failCount) { this.failCount = failCount; }
        public int getErrorCount() { return errorCount; }
        public void setErrorCount(int errorCount) { this.errorCount = errorCount; }
        public String getErrorMessage() { return errorMessage; }
        public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
        public LocalDateTime getStartTime() { return startTime; }
        public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
        public LocalDateTime getEndTime() { return endTime; }
        public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

        @Override
        public String toString() {
            return String.format("Total: %d, Success: %d, Fail: %d",
                    totalCount, successCount, failCount);
        }
    }

    // 默认批次大小 - 减小批次大小以减少连接压力
    protected static final int DEFAULT_BATCH_SIZE =2000;
    
    // 默认最大重试次数
    protected static final int DEFAULT_MAX_RETRY = 3;
    
    // 重试间隔时间（毫秒）
    protected static final long RETRY_INTERVAL_MS = 1000;

    /**
     * 获取批次大小
     * 子类可以覆盖此方法自定义批次大小
     */
    protected int getBatchSize() {
        return DEFAULT_BATCH_SIZE;
    }
    
    /**
     * 获取最大重试次数
     * 子类可以覆盖此方法自定义重试次数
     */
    protected int getMaxRetry() {
        return DEFAULT_MAX_RETRY;
    }
    
    /**
     * 获取重试间隔时间
     * 子类可以覆盖此方法自定义重试间隔
     */
    protected long getRetryIntervalMs() {
        return RETRY_INTERVAL_MS;
    }

    /**
     * 批量插入数据的通用实现
     */
    @Override
    public InsertResult batchInsert(String csvFilePath) {
        InsertResult result = new InsertResult();
        result.setStartTime(LocalDateTime.now());
        logger.info("开始批量插入数据: {}", csvFilePath);

        // 验证文件路径
        if (csvFilePath == null || csvFilePath.isEmpty()) {
            result.setErrorMessage("CSV文件路径为空");
            result.setEndTime(LocalDateTime.now());
            logger.error("CSV文件路径为空");
            return result;
        }

        try {
            List<T> batch = new ArrayList<>();
            int totalCount = 0;
            int successCount = 0;
            int errorCount = 0;

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(csvFilePath), StandardCharsets.UTF_8))) {
                String line;
                boolean isFirstLine = true;
                logger.info("开始读取CSV文件，使用UTF-8编码: {}", csvFilePath);

                while ((line = reader.readLine()) != null) {
                    // 跳过空行
                    if (line.trim().isEmpty()) {
                        logger.debug("跳过空行");
                        continue;
                    }
                    
                    if (isFirstLine) {
                        isFirstLine = false;
                        logger.info("跳过CSV标题行: {}", line);
                        continue; // 跳过标题行
                    }

                    totalCount++;

                    try {
                        T entity = parseFromCsvLine(line);
                        if (entity != null) {
                            batch.add(entity);
                            logger.debug("第 {} 行解析成功，已加入批次", totalCount);

                            // 当批次达到指定大小时进行批量插入
                            if (batch.size() >= getBatchSize()) {
                                logger.info("批次达到 {} 条，开始处理批次", getBatchSize());
                                
                                // 使用带重试机制的处理方法
                                try {
                                    processBatchWithRetry(batch);
                                    successCount += batch.size();
                                    logger.info("批次处理完成，成功插入 {} 条记录", batch.size());
                                } catch (Exception e) {
                                    logger.error("批次处理失败，错误信息: {}", e.getMessage());
                                    errorCount += batch.size();
                                }
                                
                                batch.clear();
                            }
                        } else {
                            // 解析返回null，但不一定是错误
                            logger.debug("第 {} 行解析返回null，跳过该行", totalCount);
                        }
                    } catch (Exception e) {
                        // 解析过程中抛出异常，这是真正的错误
                        logger.error("第 {} 行解析数据失败，行内容: {}", totalCount, line);
                        logger.error("错误信息: {}", e.getMessage());
                        errorCount++;
                    }
                }

                // 处理剩余的数据
                if (!batch.isEmpty()) {
                    logger.info("处理剩余 {} 条记录", batch.size());
                    try {
                        processBatchWithRetry(batch);
                        successCount += batch.size();
                        logger.info("剩余批次处理完成，成功插入 {} 条记录", batch.size());
                    } catch (Exception e) {
                        logger.error("剩余批次处理失败，错误信息: {}", e.getMessage());
                        errorCount += batch.size();
                    }
                    batch.clear();
                }
            }

            result.setTotalCount(totalCount);
            result.setSuccessCount(successCount);
            result.setErrorCount(errorCount);
            result.setEndTime(LocalDateTime.now());

            logger.info("数据插入完成: {} 总行数, {} 成功, {} 失败", 
                        result.getTotalCount(), result.getSuccessCount(), result.getErrorCount());

        } catch (Exception e) {
            result.setErrorMessage("处理CSV文件时发生错误: " + e.getMessage());
            result.setEndTime(LocalDateTime.now());
            logger.error("批量插入数据失败: {}", e.getMessage());
            logger.error("堆栈跟踪: ", e);
        }

        return result;
    }

    /**
     * 处理数据批次
     * 子类必须实现此方法来提供具体的数据处理逻辑
     */
    @Override
    public abstract void processBatch(List<T> batch);
    
    /**
     * 带重试机制的批次处理方法
     * @param batch 数据批次
     * @throws Exception 处理失败异常
     */
    protected void processBatchWithRetry(List<T> batch) throws Exception {
        int maxRetry = getMaxRetry();
        int retryCount = 0;
        long retryInterval = getRetryIntervalMs();
        
        while (true) {
            try {
                processBatch(batch);
                return; // 处理成功，直接返回
            } catch (Exception e) {
                retryCount++;
                
                // 判断是否是数据库连接问题
                boolean isConnectionError = e.getMessage() != null && 
                    (e.getMessage().contains("Connection is closed") || 
                     e.getMessage().contains("connection") ||
                     e.getMessage().contains("Connection refused"));
                
                // 如果是连接问题且未达到最大重试次数，则进行重试
                if (isConnectionError && retryCount <= maxRetry) {
                    logger.warn("批次处理发生连接问题，准备重试（第{}次/{})，错误信息: {}", 
                               retryCount, maxRetry, e.getMessage());
                    
                    // 等待指定时间后重试
                    try {
                        Thread.sleep(retryInterval);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new Exception("重试过程中线程被中断", ie);
                    }
                    
                    // 重试间隔递增（指数退避）
                    retryInterval *= 2;
                } else {
                    // 不是连接问题或者已达到最大重试次数，直接抛出异常
                    logger.error("批次处理失败，已达到最大重试次数或非连接错误，抛出异常: {}", e.getMessage());
                    throw e;
                }
            }
        }
    }

    /**
     * 从CSV行解析实体对象
     * 子类必须实现此方法来提供具体的解析逻辑
     */
    @Override
    public abstract T parseFromCsvLine(String line);
}