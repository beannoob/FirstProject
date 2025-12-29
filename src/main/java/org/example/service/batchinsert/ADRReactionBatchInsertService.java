package org.example.service.batchinsert;

import org.example.entity.ADR.ADRReaction;
import org.example.mapper.ADRReactionMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * ADR Reaction批量插入服务类
 * 用于从CSV文件批量插入ADR Reaction数据
 */
@Service
public class ADRReactionBatchInsertService extends AbstractBatchInsertService<ADRReaction> {

    private static final Logger logger = LoggerFactory.getLogger(ADRReactionBatchInsertService.class);

    @Autowired
    private ADRReactionMapper adrReactionMapper;

    /**
     * 处理ADR Reaction数据批次
     */
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void processBatch(List<ADRReaction> batch) {
        if (batch == null || batch.isEmpty()) {
            logger.warn("ADR Reaction批量数据为空，跳过处理");
            return;
        }

        try {
            logger.debug("开始批量插入 {} 条ADR Reaction记录", batch.size());
            int insertedCount = adrReactionMapper.batchInsert(batch);
            logger.debug("成功批量插入 {} 条ADR Reaction记录", insertedCount);
        } catch (Exception e) {
            logger.error("批量插入ADR Reaction记录失败: {}", e.getMessage());
            logger.debug("堆栈跟踪: ", e);

            // 记录第一条记录的详细信息，帮助调试
            if (!batch.isEmpty()) {
                ADRReaction firstRecord = batch.get(0);
                logger.error("第一条失败记录的详细信息 - ADR ID: {}, 类型ID: {}, 类型名称: {}",
                        firstRecord.getAdrId(), firstRecord.getAdrTypeId(), firstRecord.getAdrTypeName());
            }

            throw new RuntimeException("ADR Reaction批量插入失败", e);
        }
    }

    /**
     * 从CSV行解析ADRReaction实体对象
     * CSV格式：id,adrId,adrTypeId,adrTypeName,organName,drugRecur,createTime,updateTime
     * 支持灵活的字段数量，至少需要基本字段
     */
    @Override
    public ADRReaction parseFromCsvLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        // 跳过标题行
        if (line.trim().startsWith("id,")) {
            return null;
        }

        try {
            // 使用更简单的分割方式，处理大多数情况
            String[] fields = line.split(",", -1);
            if (fields.length < 6) { // 至少需要6个基本字段
                logger.warn("CSV行字段数量不足，至少需要6个字段，实际只有{}个", fields.length);
                return null;
            }

            ADRReaction reaction = new ADRReaction();

            // 0. id
            if (!fields[0].trim().isEmpty()) {
                reaction.setId(Long.parseLong(fields[0].trim()));
            }

            // 1. adrId
            if (!fields[1].trim().isEmpty()) {
                reaction.setAdrId(Long.parseLong(fields[1].trim()));
            }

            // 2. adrTypeId
            reaction.setAdrTypeId(trimQuotes(fields[2]));

            // 3. adrTypeName
            reaction.setAdrTypeName(trimQuotes(fields[3]));

            // 4. organName
            reaction.setOrganName(trimQuotes(fields[4]));

            // 5. drugRecur
            if (fields.length > 5 && !fields[5].trim().isEmpty()) {
                reaction.setDrugRecur(trimQuotes(fields[5]));
            }

            // 6. createTime
            if (fields.length > 6 && !fields[6].trim().isEmpty()) {
                try {
                    reaction.setCreateTime(parseDateTime(fields[6].trim()));
                } catch (Exception e) {
                    logger.warn("解析createTime失败: {}, 使用当前时间", fields[6].trim());
                    reaction.setCreateTime(LocalDateTime.now());
                }
            }

            // 7. updateTime
            if (fields.length > 7 && !fields[7].trim().isEmpty()) {
                try {
                    reaction.setUpdateTime(parseDateTime(fields[7].trim()));
                } catch (Exception e) {
                    logger.warn("解析updateTime失败: {}, 使用当前时间", fields[7].trim());
                    reaction.setUpdateTime(LocalDateTime.now());
                }
            }

            return reaction;
        } catch (Exception e) {
            logger.error("解析ADRReaction CSV行失败: {}", e.getMessage());
            return null;
        }
    }

    /**
     * 去除字符串两端的引号
     */
    private String trimQuotes(String str) {
        if (str == null) return "";
        String trimmed = str.trim();
        if (trimmed.startsWith("\"") && trimmed.endsWith("\"")) {
            return trimmed.substring(1, trimmed.length() - 1);
        }
        return trimmed;
    }

    /**
     * 解析日期时间字符串，支持多种格式
     */
    private LocalDateTime parseDateTime(String dateTimeStr) {
        if (dateTimeStr == null || dateTimeStr.trim().isEmpty()) {
            return LocalDateTime.now();
        }
        
        // 支持多种日期时间格式
        String[] formats = {
            "yyyy-MM-dd HH:mm:ss",
            "yyyy-MM-dd",
            "yyyy/MM/dd HH:mm:ss",
            "yyyy/MM/dd"
        };
        
        for (String format : formats) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
                if (format.contains("HH:mm:ss")) {
                    return LocalDateTime.parse(dateTimeStr, formatter);
                } else {
                    // 如果是日期格式，转换为LocalDateTime（时间部分设为00:00:00）
                    return LocalDate.parse(dateTimeStr, formatter).atStartOfDay();
                }
            } catch (Exception ignored) {
                // 尝试下一个格式
            }
        }
        
        // 如果所有格式都失败，记录日志并返回当前时间
        logger.warn("无法解析日期时间格式: {}", dateTimeStr);
        return LocalDateTime.now();
    }



    /**
     * 可选的：自定义批次大小
     */
    @Override
    protected int getBatchSize() {
        return 500; // ADR Reaction记录可能较多，使用较小的批次大小
    }
}