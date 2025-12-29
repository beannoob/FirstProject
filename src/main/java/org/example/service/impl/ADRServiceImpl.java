package org.example.service.impl;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.ADR.ADR;
import org.example.mapper.ADRMapper;
import org.example.service.ADRService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * ADR(不良反应)服务实现类
 * 实现ADRService接口中定义的所有业务逻辑方法
 */
@Service
public class ADRServiceImpl implements ADRService {

    @Autowired
    private ADRMapper adrMapper;

    @Override
    public List<ADR> findAll() {
        return adrMapper.findAll();
    }

    @Override
    public ADR findById(Long id) {
        return adrMapper.findById(id);
    }

    @Override
    public List<ADR> findByPatientId(Long patientId) {
        return adrMapper.findByPatientId(patientId);
    }

    @Override
    public List<ADR> findByPatientName(String patientName) {
        return adrMapper.findByPatientName(patientName);
    }

    @Override
    public List<ADR> findByPatientGender(String patientGender) {
        return adrMapper.findByPatientGender(patientGender);
    }

    @Override
    public List<ADR> findByAdrTypeNames(String adrTypeNames) {
        return adrMapper.findByAdrTypeNames(adrTypeNames);
    }

    @Override
    public List<ADR> findByOrganNames(String organNames) {
        return adrMapper.findByOrganNames(organNames);
    }

    @Override
    public List<ADR> findByAdrReportTypes(String adrReportTypes) {
        return adrMapper.findByAdrReportTypes(adrReportTypes);
    }

    @Override
    public List<ADR> findByReportTimeRange(LocalDateTime startDate, LocalDateTime endDate) {
        return adrMapper.findByReportTimeRange(startDate, endDate);
    }

    @Override
    public List<ADR> findByBirthDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return adrMapper.findByBirthDateRange(startDate, endDate);
    }

    @Override
    public List<ADR> findByDrugIds(String drugIds) {
        return adrMapper.findByDrugIds(drugIds);
    }

    @Override
    public List<ADR> findByDrugNames(String drugNames) {
        return adrMapper.findByDrugNames(drugNames);
    }

    @Override
    public List<ADR> findByOutcome(String outcome) {
        return adrMapper.findByOutcome(outcome);
    }

    @Override
    public List<ADR> findByPatientIdOrNameLike(String keyword) {
        return adrMapper.findByPatientIdOrNameLike(keyword);
    }

    @Override
    public List<ADR> findByPage(int offset, int limit) {
        return adrMapper.findByPage(offset, limit);
    }

    @Override
    public List<ADR> findByConditions(Long patientId, String patientName, String patientGender, String outcome) {
        return adrMapper.findByConditions(patientId, patientName, patientGender, outcome);
    }

    @Override
    public int insert(ADR adr) {
        // 插入前设置创建时间和更新时间
        adr.setCreateTime(LocalDateTime.now());
        adr.setUpdateTime(LocalDateTime.now());
        return adrMapper.insert(adr);
    }

    @Override
    public int update(ADR adr) {
        // 更新时设置更新时间
        adr.setUpdateTime(LocalDateTime.now());
        return adrMapper.update(adr);
    }

    @Override
    public int deleteById(Long id) {
        return adrMapper.deleteById(id);
    }

    @Override
    public int deleteByPatientId(Long patientId) {
        return adrMapper.deleteByPatientId(patientId);
    }

    @Override
    public int deleteByPatientName(String patientName) {
        return adrMapper.deleteByPatientName(patientName);
    }

    @Override
    public int deleteByTimeRange(LocalDateTime startDate, LocalDateTime endDate) {
        return adrMapper.deleteByTimeRange(startDate, endDate);
    }

    @Override
    public boolean existsById(Long id) {
        return adrMapper.existsById(id);
    }

    @Override
    public boolean existsByPatientId(Long patientId) {
        return adrMapper.existsByPatientId(patientId);
    }

    @Override
    public Long countAll() {
        return adrMapper.countAll();
    }

    @Override
    public Long countByPatientId(Long patientId) {
        return adrMapper.countByPatientId(patientId);
    }

    @Override
    public int batchInsert(List<ADR> records) {
        // 批量插入前设置创建时间和更新时间
        if (records != null && !records.isEmpty()) {
            LocalDateTime now = LocalDateTime.now();
            for (ADR record : records) {
                record.setCreateTime(now);
                record.setUpdateTime(now);
            }
        }
        return adrMapper.batchInsert(records);
    }

    @Override
    public int batchUpdate(List<ADR> records) {
        // 批量更新时设置更新时间
        if (records != null && !records.isEmpty()) {
            LocalDateTime now = LocalDateTime.now();
            for (ADR record : records) {
                record.setUpdateTime(now);
            }
        }
        return adrMapper.batchUpdate(records);
    }

    @Override
    public Object[] getStatistics() {
        return adrMapper.getStatistics();
    }

    @Override
    public List<Object[]> countByGender() {
        return adrMapper.countByGender();
    }

    @Override
    public List<Object[]> countByOutcome() {
        return adrMapper.countByOutcome();
    }

    @Override
    public List<ADR> findRecentRecords(int limit) {
        return adrMapper.findRecentRecords(limit);
    }

    @Override
    public int truncateTable() {
        return adrMapper.truncateTable();
    }
    
    @Override
    public PageResult<ADR> findPage(PageRequest pageRequest) {
        // 查询数据列表
        List<ADR> data = adrMapper.findPageWithConditions(
            pageRequest.getKeyword(),
            pageRequest.getStartDate(),
            pageRequest.getEndDate(),
            pageRequest.getSortField(),
            pageRequest.getSortOrder(),
            pageRequest.getOffset(),
            pageRequest.getLimit()
        );
        
        // 查询总记录数
        Long total = adrMapper.countPageWithConditions(
            pageRequest.getKeyword(),
            pageRequest.getStartDate(),
            pageRequest.getEndDate()
        );
        
        // 确保total不为null
        if (total == null) {
            total = 0L;
        }
        
        // 确保data不为null
        if (data == null) {
            data = new java.util.ArrayList<>();
        }
        
        return PageResult.of(data, total, pageRequest.getPage(), pageRequest.getPageSize());
    }
    
    @Override
    public int generateMonthlyStatistics() {
        return adrMapper.generateMonthlyStatistics();
    }
    
    @Override
    public List<Map<String, Object>> findAllMonthlyStatistics() {
        return adrMapper.findAllMonthlyStatistics();
    }

    @Override
    public List<Map<String, Object>> findMonthlyStatisticsByYearAndMonth(int year, int month) {
        return adrMapper.findMonthlyStatisticsByYearAndMonth(year, month);
    }
}