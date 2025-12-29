package org.example.controller;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.ADR.ADRDrugRecord;

import org.example.response.Result;
import org.example.service.ADRDrugRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * ADR用药记录 RESTful API 控制器
 * 演示如何使用MyBatis数据访问层
 */
@RestController
@RequestMapping("/api/adr-drug-records")
public class ADRDrugRecordController {

    @Autowired
    private ADRDrugRecordService drugRecordService;

    /**
     * 添加用药记录
     */
    @PostMapping
    public boolean addDrugRecord(@RequestBody ADRDrugRecord record) {
        return drugRecordService.addDrugRecord(record);
    }

    /**
     * 批量添加用药记录
     */
    @PostMapping("/batch")
    public boolean batchAddDrugRecords(@RequestBody List<ADRDrugRecord> records) {
        return drugRecordService.batchAddDrugRecords(records);
    }

    /**
     * 获取所有用药记录
     */
    @GetMapping
    public List<ADRDrugRecord> getAllDrugRecords() {
        return drugRecordService.getAllDrugRecords();
    }

    /**
     * 根据ID获取用药记录
     */
    @GetMapping("/{id}")
    public ADRDrugRecord getDrugRecord(@PathVariable Long id) {
        return drugRecordService.getDrugRecordById(id);
    }

    /**
     * 根据ADR记录ID获取用药记录列表
     */
    @GetMapping("/adr/{adrId}")
    public List<ADRDrugRecord> getDrugRecordsByAdrId(@PathVariable Integer adrId) {
        return drugRecordService.getDrugRecordsByAdrId(Long.valueOf(adrId));
    }

    /**
     * 根据药品ID获取用药记录列表
     */
    @GetMapping("/medicine/{medicineId}")
    public List<ADRDrugRecord> getDrugRecordsByMedicineId(@PathVariable String medicineId) {
        return drugRecordService.getDrugRecordsByMedicineId(medicineId);
    }

    /**
     * 根据药品名称获取用药记录列表
     */
    @GetMapping("/medicine-name/{medicineName}")
    public List<ADRDrugRecord> getDrugRecordsByMedicineName(@PathVariable String medicineName) {
        return drugRecordService.getDrugRecordsByMedicineName(medicineName);
    }

    /**
     * 获取正在用药的记录
     */
    @GetMapping("/currently-using")
    public List<ADRDrugRecord> getCurrentlyUsingDrugRecords() {
        return drugRecordService.getCurrentlyUsingDrugRecords();
    }

    /**
     * 获取已停止用药的记录
     */
    @GetMapping("/stopped-using")
    public List<ADRDrugRecord> getStoppedUsingDrugRecords() {
        return drugRecordService.getStoppedUsingDrugRecords();
    }



    /**
     * 获取最近添加的用药记录
     */
    @GetMapping("/recent/{limit}")
    public List<ADRDrugRecord> getRecentDrugRecords(@PathVariable int limit) {
        return drugRecordService.getRecentDrugRecords(limit);
    }

    /**
     * 更新用药记录
     */
    @PutMapping("/{id}")
    public boolean updateDrugRecord(@PathVariable Long id, @RequestBody ADRDrugRecord record) {
        record.setId(id);
        return drugRecordService.updateDrugRecord(record);
    }

    /**
     * 删除用药记录
     */
    @DeleteMapping("/{id}")
    public boolean deleteDrugRecord(@PathVariable Long id) {
        return drugRecordService.deleteDrugRecord(id);
    }

    /**
     * 根据ADR记录ID删除所有用药记录
     */
    @DeleteMapping("/adr/{adrId}")
    public boolean deleteDrugRecordsByAdrId(@PathVariable long adrId) {
        return drugRecordService.deleteDrugRecordsByAdrId(adrId);
    }

    /**
     * 根据时间范围查询用药记录
     */
    @GetMapping("/time-range")
    public List<ADRDrugRecord> getDrugRecordsByTimeRange(
            @RequestParam String startDate, 
            @RequestParam String endDate) {
        LocalDateTime start = LocalDateTime.parse(startDate);
        LocalDateTime end = LocalDateTime.parse(endDate);
        return drugRecordService.getDrugRecordsByBeginUseRange(start, end);
    }
    
    /**
     * 分页查询用药记录（支持关键词搜索、日期范围、排序）
     * GET /api/adr-drug-records/page?page=1&pageSize=10&keyword=xxx&startDate=xxx&endDate=xxx&sortField=xxx&sortOrder=xxx
     */
    @GetMapping("/page")
    public Result<PageResult<ADRDrugRecord>> findPage(
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endDate,
            @RequestParam(required = false) String sortField,
            @RequestParam(required = false, defaultValue = "DESC") String sortOrder) {
        try {
            PageRequest pageRequest = new PageRequest();
            pageRequest.setPage(page);
            pageRequest.setPageSize(pageSize);
            pageRequest.setKeyword(keyword);
            pageRequest.setStartDate(startDate);
            pageRequest.setEndDate(endDate);
            pageRequest.setSortField(sortField);
            pageRequest.setSortOrder(sortOrder);
            
            PageResult<ADRDrugRecord> result = drugRecordService.findPage(pageRequest);
            return Result.success(result, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
}