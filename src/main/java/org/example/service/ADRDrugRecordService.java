package org.example.service;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.ADR.ADRDrugRecord;

import org.example.mapper.ADRDrugRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * ADR用药记录 Service 层
 * 提供业务逻辑处理和数据访问封装
 */
@Service
public class ADRDrugRecordService {

    @Autowired
    private ADRDrugRecordMapper drugRecordMapper;

    /**
     * 添加用药记录
     */
    public boolean addDrugRecord(ADRDrugRecord record) {
        if (record.getCreateTime() == null) {
            record.setCreateTime(LocalDateTime.now());
        }
        record.setUpdateTime(LocalDateTime.now());
        return drugRecordMapper.insert(record) > 0;
    }

    /**
     * 批量添加用药记录
     */
    public boolean batchAddDrugRecords(List<ADRDrugRecord> records) {
        if (records == null || records.isEmpty()) {
            return false;
        }
        
        records.forEach(record -> {
            if (record.getCreateTime() == null) {
                record.setCreateTime(LocalDateTime.now());
            }
            record.setUpdateTime(LocalDateTime.now());
        });
        
        return drugRecordMapper.batchInsert(records) > 0;
    }

    /**
     * 根据ID获取用药记录
     */
    public ADRDrugRecord getDrugRecordById(Long id) {
        return drugRecordMapper.findById(id);
    }

    /**
     * 获取所有用药记录
     */
    public List<ADRDrugRecord> getAllDrugRecords() {
        return drugRecordMapper.findAll();
    }

    /**
     * 根据ADR记录ID获取用药记录列表
     */
    public List<ADRDrugRecord> getDrugRecordsByAdrId(Long adrId) {
        return drugRecordMapper.findByAdrId(adrId);
    }

    /**
     * 根据药品ID获取用药记录列表
     */
    public List<ADRDrugRecord> getDrugRecordsByMedicineId(String medicineId) {
        return drugRecordMapper.findByMedicineId(medicineId);
    }

    /**
     * 根据药品名称获取用药记录列表
     */
    public List<ADRDrugRecord> getDrugRecordsByMedicineName(String medicineName) {
        return drugRecordMapper.findByMedicineName(medicineName);
    }

    /**
     * 根据主要成分获取用药记录列表
     */
    public List<ADRDrugRecord> getDrugRecordsByActiveIngredient(String activeIngredient) {
        return drugRecordMapper.findByActiveIngredient(activeIngredient);
    }

    /**
     * 更新用药记录
     */
    public boolean updateDrugRecord(ADRDrugRecord record) {
        if (record == null || record.getId() == null) {
            return false;
        }
        record.setUpdateTime(LocalDateTime.now());
        return drugRecordMapper.update(record) > 0;
    }

    /**
     * 删除用药记录
     */
    public boolean deleteDrugRecord(Long id) {
        return drugRecordMapper.deleteById(id) > 0;
    }

    /**
     * 根据ADR记录ID删除所有用药记录
     */
    public boolean deleteDrugRecordsByAdrId(Long adrId) {
        return drugRecordMapper.deleteByAdrId(adrId) > 0;
    }

    /**
     * 根据药品ID删除所有用药记录
     */
    public boolean deleteDrugRecordsByMedicineId(String medicineId) {
        return drugRecordMapper.deleteByMedicineId(medicineId) > 0;
    }

    /**
     * 检查用药记录是否存在
     */
    public boolean drugRecordExists(Long id) {
        return drugRecordMapper.existsById(id);
    }

    /**
     * 获取指定ADR记录中的用药记录数量
     */
    public Long getDrugRecordCountByAdrId(Long adrId) {
        return drugRecordMapper.countByAdrId(adrId);
    }

    /**
     * 获取指定药品的用药记录数量
     */
    public Long getDrugRecordCountByMedicineId(String medicineId) {
        return drugRecordMapper.countByMedicineId(medicineId);
    }



    /**
     * 获取正在用药的记录
     */
    public List<ADRDrugRecord> getCurrentlyUsingDrugRecords() {
        return drugRecordMapper.findCurrentlyUsing();
    }

    /**
     * 获取已停止用药的记录
     */
    public List<ADRDrugRecord> getStoppedUsingDrugRecords() {
        return drugRecordMapper.findStoppedUsing();
    }

    /**
     * 获取最近添加的用药记录
     */
    public List<ADRDrugRecord> getRecentDrugRecords(int limit) {
        return drugRecordMapper.findRecentRecords(limit);
    }

    /**
     * 获取指定ADR记录中用量最大的用药记录
     */
    public List<ADRDrugRecord> getTopDosageDrugRecordsByAdrId(Long adrId) {
        return drugRecordMapper.findByAdrIdOrderByTotalDosageDesc(adrId);
    }

    /**
     * 获取用药时间最长的记录
     */
    public List<ADRDrugRecord> getLongestDurationDrugRecords() {
        return drugRecordMapper.findByDurationDesc();
    }

    /**
     * 根据时间范围删除用药记录
     */
    public boolean deleteDrugRecordsByTimeRange(LocalDateTime startDate, LocalDateTime endDate) {
        return drugRecordMapper.deleteByTimeRange(startDate, endDate) > 0;
    }

    /**
     * 清空所有用药记录（谨慎使用）
     */
    public boolean clearAllDrugRecords() {
        return drugRecordMapper.truncateTable() >= 0;
    }

    /**
     * 根据去激发反应类型获取用药记录
     */
    public List<ADRDrugRecord> getDrugRecordsByDechallenge(String dechallenge) {
        return drugRecordMapper.findByDechallenge(dechallenge);
    }

    /**
     * 根据再激发反应类型获取用药记录
     */
    public List<ADRDrugRecord> getDrugRecordsByRechallenge(String rechallenge) {
        return drugRecordMapper.findByRechallenge(rechallenge);
    }

    /**
     * 根据ADR ID和药品名称列表查找用药记录
     * 这个方法可以与ADRDrugRecord实体类的containNames方法配合使用
     */
    public List<ADRDrugRecord> findDrugRecordsByAdrIdAndDrugNames(Long adrId, List<String> drugNames) {
        if (drugNames == null || drugNames.isEmpty()) {
            return drugRecordMapper.findByAdrId(adrId);
        }
        return drugRecordMapper.findByAdrIdAndDrugNames(adrId, drugNames);
    }

    /**
     * 批量更新用药记录
     */
    public boolean batchUpdateDrugRecords(List<ADRDrugRecord> records) {
        if (records == null || records.isEmpty()) {
            return false;
        }
        
        records.forEach(record -> record.setUpdateTime(LocalDateTime.now()));
        return drugRecordMapper.batchUpdate(records) > 0;
    }

    /**
     * 获取用药频率统计
     */
    public List<Object[]> getFrequencyStatistics() {
        // 这里应该从Mapper获取统计信息
        // 需要根据实际的Mapper方法实现
        return drugRecordMapper.countByDechallenge();
    }

    /**
     * 根据用药时间范围查询记录
     */
    public List<ADRDrugRecord> getDrugRecordsByBeginUseRange(LocalDateTime startDate, LocalDateTime endDate) {
        return drugRecordMapper.findByBeginUseBetween(startDate, endDate);
    }

    public List<ADRDrugRecord> getDrugRecordsByLastUseRange(LocalDateTime startDate, LocalDateTime endDate) {
        return drugRecordMapper.findByLastUseBetween(startDate, endDate);
    }
    
    /**
     * 分页查询用药记录（支持关键词搜索、日期范围、排序）
     * @param pageRequest 分页请求参数
     * @return 分页结果
     */
    public PageResult<ADRDrugRecord> findPage(PageRequest pageRequest) {
        // 查询数据列表
        List<ADRDrugRecord> data = drugRecordMapper.findPage(
            pageRequest.getKeyword(),
            pageRequest.getStartDate(),
            pageRequest.getEndDate(),
            pageRequest.getSortField(),
            pageRequest.getSortOrder(),
            pageRequest.getOffset(),
            pageRequest.getLimit()
        );
        
        // 查询总记录数
        Long total = drugRecordMapper.countPage(
            pageRequest.getKeyword(),
            pageRequest.getStartDate(),
            pageRequest.getEndDate()
        );
        
        return PageResult.of(data, total, pageRequest.getPage(), pageRequest.getPageSize());
    }
}