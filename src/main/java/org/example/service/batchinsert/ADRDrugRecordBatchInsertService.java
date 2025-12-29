package org.example.service.batchinsert;

import org.example.entity.ADR.ADRDrugRecord;
import org.example.mapper.ADRDrugRecordMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * ADRDrugRecord批量插入服务类
 * 用于从CSV文件批量插入ADR用药记录数据
 */
@Service
public class ADRDrugRecordBatchInsertService extends AbstractBatchInsertService<ADRDrugRecord> {

    private static final Logger logger = LoggerFactory.getLogger(ADRDrugRecordBatchInsertService.class);

    @Autowired
    private ADRDrugRecordMapper adrDrugRecordMapper;

    /**
     * 处理ADRDrugRecord数据批次
     * 直接调用批量插入方法
     */
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void processBatch(List<ADRDrugRecord> batch) {
        if (batch == null || batch.isEmpty()) {
            logger.warn("ADRDrugRecord批量数据为空，跳过处理");
            return;
        }

        try {
            logger.debug("开始批量插入 {} 条ADRDrugRecord记录", batch.size());
            int insertedCount = adrDrugRecordMapper.batchInsert(batch);
            logger.debug("成功批量插入 {} 条ADRDrugRecord记录", insertedCount);
        } catch (Exception e) {
            logger.error("批量插入ADRDrugRecord记录失败: {}", e.getMessage());
            logger.debug("堆栈跟踪: ", e);

            // 记录第一条记录的详细信息，帮助调试
            if (!batch.isEmpty()) {
                ADRDrugRecord firstRecord = batch.get(0);
                logger.error("第一条失败记录的详细信息 - ADR ID: {}, 药品名称: {}",
                        firstRecord.getAdrId(), firstRecord.getMedicineName());
            }

            throw new RuntimeException("ADRDrugRecord批量插入失败", e);
        }
    }

    /**
     * 从CSV行解析ADRDrugRecord实体对象
     * CSV格式：id,adrId,medicineId,medicineName,activeIngredient,totalDosage,totalDosageUnit,beginUse,lastUse,lastDosage,lastDosageUnit,lastPreDosage,dechallenge,rechallenge,freq,createTime,updateTime
     */
    @Override
    public ADRDrugRecord parseFromCsvLine(String line) {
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
            if (fields.length < 5) { // 至少需要5个基本字段
                logger.warn("CSV行字段数量不足，至少需要5个字段，实际只有{}个", fields.length);
                return null;
            }

            ADRDrugRecord record = new ADRDrugRecord();

            // 0. id
            if (!fields[0].trim().isEmpty()) {
                record.setId(Long.parseLong(fields[0].trim()));
            }

            // 1. adrId
            if (!fields[1].trim().isEmpty()) {
                record.setAdrId(Long.parseLong(fields[1].trim()));
            }

            // 2. medicineId
            record.setMedicineId(trimQuotes(fields[2]));

            // 3. medicineName
            record.setMedicineName(trimQuotes(fields[3]));

            // 4. activeIngredient
            record.setActiveIngredient(trimQuotes(fields[4]));

            // 5. totalDosage
            if (!fields[5].trim().isEmpty()) {
                try {
                    record.setTotalDosage(new BigDecimal(fields[5].trim()));
                } catch (NumberFormatException e) {
                    logger.warn("总剂量格式错误: {}", fields[5].trim());
                }
            }

            // 6. totalDosageUnit
            record.setTotalDosageUnit(trimQuotes(fields[6]));

            // 7. beginUse
            if (fields.length > 7 && !fields[7].trim().isEmpty()) {
                try {
                    record.setBeginUse(parseDateTime(fields[7].trim()));
                } catch (Exception e) {
                    logger.warn("解析beginUse失败: {}, 使用当前时间", fields[7].trim());
                    record.setBeginUse(LocalDateTime.now());
                }
            }

            // 8. lastUse
            if (fields.length > 8 && !fields[8].trim().isEmpty()) {
                try {
                    record.setLastUse(parseDateTime(fields[8].trim()));
                } catch (Exception e) {
                    logger.warn("解析lastUse失败: {}, 使用当前时间", fields[8].trim());
                    record.setLastUse(LocalDateTime.now());
                }
            }

            // 9. lastDosage
            if (!fields[9].trim().isEmpty()) {
                try {
                    record.setLastDosage(new BigDecimal(fields[9].trim()));
                } catch (NumberFormatException e) {
                    logger.warn("最后剂量格式错误: {}", fields[9].trim());
                }
            }

            // 10. lastDosageUnit
            record.setLastDosageUnit(trimQuotes(fields[10]));

            // 11. lastPreDosage
            if (!fields[11].trim().isEmpty()) {
                try {
                    record.setLastPreDosage(new BigDecimal(fields[11].trim()));
                } catch (NumberFormatException e) {
                    logger.warn("最后前次剂量格式错误: {}", fields[11].trim());
                }
            }

            // 12. dechallenge
            record.setDechallenge(trimQuotes(fields[12]));

            // 13. rechallenge
            record.setRechallenge(trimQuotes(fields[13]));

            // 14. freq
            record.setFreq(trimQuotes(fields[14]));

            // 15. createTime
            if (fields.length > 15 && !fields[15].trim().isEmpty()) {
                try {
                    record.setCreateTime(parseDateTime(fields[15].trim()));
                } catch (Exception e) {
                    logger.warn("解析createTime失败: {}, 使用当前时间", fields[15].trim());
                    record.setCreateTime(LocalDateTime.now());
                }
            }

            // 16. updateTime
            if (fields.length > 16 && !fields[16].trim().isEmpty()) {
                try {
                    record.setUpdateTime(parseDateTime(fields[16].trim()));
                } catch (Exception e) {
                    logger.warn("解析updateTime失败: {}, 使用当前时间", fields[16].trim());
                    record.setUpdateTime(LocalDateTime.now());
                }
            }

            return record;
        } catch (Exception e) {
            logger.error("解析ADRDrugRecord CSV行失败: {}", e.getMessage());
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
     * 简单高效的CSV分割方法
     * 只处理基础的引号情况，性能优先
     */
    private String[] simpleCsvSplit(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                // 切换引号状态
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                // 字段结束
                fields.add(currentField.toString());
                currentField.setLength(0);
            } else {
                // 普通字符
                currentField.append(c);
            }
        }

        // 添加最后一个字段
        fields.add(currentField.toString());

        return fields.toArray(new String[0]);
    }
    
    /**
     * 移除字符串首尾的引号
     */
    private String removeQuotes(String str) {
        if (str == null) {
            return "";
        }
        String trimmed = str.trim();
        if (trimmed.startsWith("\"") && trimmed.endsWith("\"")) {
            return trimmed.substring(1, trimmed.length() - 1);
        }
        return trimmed;
    }
    
    /**
     * 简单解析日期时间
     */
    private LocalDateTime simpleParseDateTime(String dateTimeStr) {
        if (dateTimeStr == null || dateTimeStr.trim().isEmpty()) {
            return LocalDateTime.now();
        }
        
        String trimmed = dateTimeStr.trim();
        try {
            if (trimmed.contains(" ")) {
                return LocalDateTime.parse(trimmed, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            } else {
                LocalDate date = LocalDate.parse(trimmed, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                return date.atStartOfDay();
            }
        } catch (Exception e) {
            return LocalDateTime.now();
        }
    }
}