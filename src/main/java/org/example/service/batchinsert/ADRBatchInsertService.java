package org.example.service.batchinsert;

import org.example.entity.ADR.ADR;
import org.example.mapper.ADRMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

/**
 * ADR批量插入服务类
 * 用于从CSV文件批量插入ADR数据
 */
@Service
public class ADRBatchInsertService extends AbstractBatchInsertService<ADR> {

    private static final Logger logger = LoggerFactory.getLogger(ADRBatchInsertService.class);

    @Autowired
    private ADRMapper adrMapper;

    /**
     * 处理ADR数据批次
     * 直接调用批量插入方法
     */
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void processBatch(List<ADR> batch) {
        if (batch != null && !batch.isEmpty()) {
            try {
                adrMapper.batchInsert(batch);
                logger.info("成功插入一批数据，数量: {}", batch.size());
            } catch (Exception e) {
                logger.error("批量插入数据失败: {}", e.getMessage());
                throw new RuntimeException("批量插入数据失败", e);
            }
        }
    }


    /**
     * 从CSV行解析ADR实体对象
     * CSV格式：id,patientId,patientName,patientBirth,patientGender,outcome,drugIds,drugNames,organIds,organNames,adrTypeIds,adrTypeNames,adrReportTimes,adrReportTypes,createTime,updateTime
     */
    @Override
    public ADR parseFromCsvLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        // 跳过标题行
        if (line.trim().startsWith("id,")) {
            return null;
        }

        try {
            String[] fields = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
            if (fields.length < 16) {
                return null;
            }

            ADR adr = new ADR();

            // 0. id
            if (!fields[0].trim().isEmpty()) {
                adr.setId(Long.parseLong(fields[0].trim()));
            }

            // 1. patientId
            if (!fields[1].trim().isEmpty()) {
                adr.setPatientId(Long.parseLong(fields[1].trim()));
            }

            // 2. patientName
            adr.setPatientName(trimQuotes(fields[2]));

            // 3. patientBirth (yyyy-MM-dd)
            if (!fields[3].trim().isEmpty()) {
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    adr.setPatientBirth(sdf.parse(fields[3].trim()));
                } catch (ParseException e) {
                    adr.setPatientBirth(new Date());
                }
            }

            // 4. patientGender
            adr.setPatientGender(trimQuotes(fields[4]));

            // 5. outcome
            adr.setOutcome(trimQuotes(fields[5]));

            // 6. drugIds
            adr.setDrugIds(trimQuotes(fields[6]));

            // 7. drugNames
            adr.setDrugNames(trimQuotes(fields[7]));

            // 8. organIds
            adr.setOrganIds(trimQuotes(fields[8]));

            // 9. organNames
            adr.setOrganNames(trimQuotes(fields[9]));

            // 10. adrTypeIds
            adr.setAdrTypeIds(trimQuotes(fields[10]));

            // 11. adrTypeNames
            adr.setAdrTypeNames(trimQuotes(fields[11]));

            // 12. adrReportTimes
            adr.setAdrReportTimes(trimQuotes(fields[12]));

            // 13. adrReportTypes
            adr.setAdrReportTypes(trimQuotes(fields[13]));

            // 14. createTime
            if (!fields[14].trim().isEmpty()) {
                adr.setCreateTime(parseDateTime(fields[14].trim()));
            }

            // 15. updateTime
            if (!fields[15].trim().isEmpty()) {
                adr.setUpdateTime(parseDateTime(fields[15].trim()));
            }

            return adr;
        } catch (Exception e) {
            logger.error("解析ADR CSV行失败: {}", e.getMessage());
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
     * 解析日期时间字符串
     */
    private LocalDateTime parseDateTime(String dateTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            return LocalDateTime.parse(dateTimeStr, formatter);
        } catch (Exception e) {
            return LocalDateTime.now();
        }
    }

}