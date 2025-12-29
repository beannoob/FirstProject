package org.example.controller;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.ADR.ADR;
import org.example.response.Result;
import org.example.service.ADRService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * ADR(不良反应)控制器
 * 提供不良反应记录的RESTful API接口
 */
@RestController
@RequestMapping("/api/adr")
@CrossOrigin
public class ADRController {

    @Autowired
    private ADRService adrService;

    // ==================== 查询相关接口 ====================

    /**
     * 查询所有ADR记录
     */
    @GetMapping("/all")
    public ResponseEntity<List<ADR>> getAll() {
        List<ADR> list = adrService.findAll();
        return ResponseEntity.ok(list);
    }

    /**
     * 根据主键ID查询ADR记录
     */
    @GetMapping("/{id}")
    public ResponseEntity<ADR> getById(@PathVariable Long id) {
        ADR adr = adrService.findById(id);
        return adr != null ? ResponseEntity.ok(adr) : ResponseEntity.notFound().build();
    }

    /**
     * 根据病人ID查询ADR记录
     */
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<ADR>> getByPatientId(@PathVariable Long patientId) {
        List<ADR> list = adrService.findByPatientId(patientId);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据病人姓名查询ADR记录
     */
    @GetMapping("/name/{patientName}")
    public ResponseEntity<List<ADR>> getByPatientName(@PathVariable String patientName) {
        List<ADR> list = adrService.findByPatientName(patientName);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据病人性别查询ADR记录
     */
    @GetMapping("/gender/{patientGender}")
    public ResponseEntity<List<ADR>> getByPatientGender(@PathVariable String patientGender) {
        List<ADR> list = adrService.findByPatientGender(patientGender);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据不良反应类型查询ADR记录
     */
    @GetMapping("/type/{adrTypeNames}")
    public ResponseEntity<List<ADR>> getByAdrTypeNames(@PathVariable String adrTypeNames) {
        List<ADR> list = adrService.findByAdrTypeNames(adrTypeNames);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据器官系统查询ADR记录
     */
    @GetMapping("/organ/{organNames}")
    public ResponseEntity<List<ADR>> getByOrganNames(@PathVariable String organNames) {
        List<ADR> list = adrService.findByOrganNames(organNames);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据报告类型查询ADR记录
     */
    @GetMapping("/report-type/{adrReportTypes}")
    public ResponseEntity<List<ADR>> getByAdrReportTypes(@PathVariable String adrReportTypes) {
        List<ADR> list = adrService.findByAdrReportTypes(adrReportTypes);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据报告时间范围查询ADR记录
     */
    @GetMapping("/report-time-range")
    public ResponseEntity<List<ADR>> getByReportTimeRange(
            @RequestParam LocalDateTime startDate,
            @RequestParam LocalDateTime endDate) {
        List<ADR> list = adrService.findByReportTimeRange(startDate, endDate);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据出生日期范围查询（年龄筛选）
     */
    @GetMapping("/birth-date-range")
    public ResponseEntity<List<ADR>> getByBirthDateRange(
            @RequestParam LocalDateTime startDate,
            @RequestParam LocalDateTime endDate) {
        List<ADR> list = adrService.findByBirthDateRange(startDate, endDate);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据药物ID查询ADR记录
     */
    @GetMapping("/drug/{drugIds}")
    public ResponseEntity<List<ADR>> getByDrugIds(@PathVariable String drugIds) {
        List<ADR> list = adrService.findByDrugIds(drugIds);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据药物名称查询ADR记录
     */
    @GetMapping("/drug-name/{drugNames}")
    public ResponseEntity<List<ADR>> getByDrugNames(@PathVariable String drugNames) {
        List<ADR> list = adrService.findByDrugNames(drugNames);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据不良反应结局查询ADR记录
     */
    @GetMapping("/outcome/{outcome}")
    public ResponseEntity<List<ADR>> getByOutcome(@PathVariable String outcome) {
        List<ADR> list = adrService.findByOutcome(outcome);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据病人ID和姓名模糊查询
     */
    @GetMapping("/search")
    public ResponseEntity<List<ADR>> search(@RequestParam String keyword) {
        List<ADR> list = adrService.findByPatientIdOrNameLike(keyword);
        return ResponseEntity.ok(list);
    }

    /**
     * 根据多个条件组合查询
     */
    @GetMapping("/conditions")
    public ResponseEntity<List<ADR>> getByConditions(
            @RequestParam(required = false) Long patientId,
            @RequestParam(required = false) String patientName,
            @RequestParam(required = false) String patientGender,
            @RequestParam(required = false) String outcome) {
        List<ADR> list = adrService.findByConditions(patientId, patientName, patientGender, outcome);
        return ResponseEntity.ok(list);
    }

    /**
     * 查找最近添加的ADR记录
     */
    @GetMapping("/recent")
    public ResponseEntity<List<ADR>> getRecentRecords(@RequestParam(defaultValue = "10") int limit) {
        List<ADR> list = adrService.findRecentRecords(limit);
        return ResponseEntity.ok(list);
    }

    // ==================== 统计相关接口 ====================

    /**
     * 统计所有ADR记录数量
     */
    @GetMapping("/count/all")
    public ResponseEntity<Long> countAll() {
        Long count = adrService.countAll();
        return ResponseEntity.ok(count);
    }

    /**
     * 统计指定病人的ADR记录数量
     */
    @GetMapping("/count/patient/{patientId}")
    public ResponseEntity<Long> countByPatientId(@PathVariable Long patientId) {
        Long count = adrService.countByPatientId(patientId);
        return ResponseEntity.ok(count);
    }

    /**
     * 统计不同性别的ADR记录数量
     */
    @GetMapping("/count/gender")
    public ResponseEntity<List<Object[]>> countByGender() {
        List<Object[]> stats = adrService.countByGender();
        return ResponseEntity.ok(stats);
    }

    /**
     * 统计不同结局的ADR记录数量
     */
    @GetMapping("/count/outcome")
    public ResponseEntity<List<Object[]>> countByOutcome() {
        List<Object[]> stats = adrService.countByOutcome();
        return ResponseEntity.ok(stats);
    }

    /**
     * 获取ADR记录统计信息
     */
    @GetMapping("/statistics")
    public ResponseEntity<Object[]> getStatistics() {
        Object[] stats = adrService.getStatistics();
        return ResponseEntity.ok(stats);
    }

    /**
     * 获取所有月度统计数据
     */
    @GetMapping("/monthly-statistics")
    public ResponseEntity<List<Map<String, Object>>> getAllMonthlyStatistics() {
        List<Map<String, Object>> stats = adrService.findAllMonthlyStatistics();
        return ResponseEntity.ok(stats);
    }

    /**
     * 根据年份和月份获取月度统计数据
     */
    @GetMapping("/monthly-statistics/by-year-month")
    public ResponseEntity<List<Map<String, Object>>> getMonthlyStatisticsByYearAndMonth(
            @RequestParam int year,
            @RequestParam int month) {
        List<Map<String, Object>> stats = adrService.findMonthlyStatisticsByYearAndMonth(year, month);
        return ResponseEntity.ok(stats);
    }
    
    /**
     * 分页查询ADR记录（支持关键词搜索、日期范围、排序）
     * GET /api/adr/page?page=1&pageSize=10&keyword=xxx&startDate=xxx&endDate=xxx&sortField=xxx&sortOrder=xxx
     */
    @GetMapping("/page")
    public Result<PageResult<ADR>> findPage(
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
            
            PageResult<ADR> result = adrService.findPage(pageRequest);
            return Result.success(result, "查询成功");
        } catch (Exception e) {
            // 记录详细错误信息到日志
            e.printStackTrace();
            System.err.println("ADR分页查询错误: " + e.getMessage());
            if (e.getCause() != null) {
                System.err.println("原因: " + e.getCause().getMessage());
            }
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    // ==================== CRUD操作接口 ====================

    /**
     * 创建新的ADR记录
     */
    @PostMapping
    public ResponseEntity<?> create(@RequestBody ADR adr) {
        int result = adrService.insert(adr);
        return result > 0 ? ResponseEntity.ok().build() : ResponseEntity.badRequest().build();
    }

    /**
     * 更新ADR记录
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ADR adr) {
        adr.setId(id);
        int result = adrService.update(adr);
        return result > 0 ? ResponseEntity.ok().build() : ResponseEntity.badRequest().build();
    }

    /**
     * 根据主键ID删除ADR记录
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        int result = adrService.deleteById(id);
        return result > 0 ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    /**
     * 根据病人ID删除ADR记录
     */
    @DeleteMapping("/patient/{patientId}")
    public ResponseEntity<?> deleteByPatientId(@PathVariable Long patientId) {
        int result = adrService.deleteByPatientId(patientId);
        return result > 0 ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    /**
     * 根据病人姓名删除ADR记录
     */
    @DeleteMapping("/name/{patientName}")
    public ResponseEntity<?> deleteByPatientName(@PathVariable String patientName) {
        int result = adrService.deleteByPatientName(patientName);
        return result > 0 ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    /**
     * 根据时间范围批量删除ADR记录
     */
    @DeleteMapping("/time-range")
    public ResponseEntity<?> deleteByTimeRange(
            @RequestParam LocalDateTime startDate,
            @RequestParam LocalDateTime endDate) {
        int result = adrService.deleteByTimeRange(startDate, endDate);
        return ResponseEntity.ok(result);
    }

    // ==================== 批量操作接口 ====================

    /**
     * 批量插入ADR记录
     */
    @PostMapping("/batch/insert")
    public ResponseEntity<?> batchInsert(@RequestBody List<ADR> records) {
        int result = adrService.batchInsert(records);
        return ResponseEntity.ok(result);
    }

    /**
     * 批量更新ADR记录
     */
    @PutMapping("/batch/update")
    public ResponseEntity<?> batchUpdate(@RequestBody List<ADR> records) {
        int result = adrService.batchUpdate(records);
        return ResponseEntity.ok(result);
    }

    // ==================== 工具方法接口 ====================

    /**
     * 根据ID检查ADR记录是否存在
     */
    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> existsById(@PathVariable Long id) {
        Boolean exists = adrService.existsById(id);
        return ResponseEntity.ok(exists);
    }

    /**
     * 根据病人ID检查ADR记录是否存在
     */
    @GetMapping("/exists/patient/{patientId}")
    public ResponseEntity<Boolean> existsByPatientId(@PathVariable Long patientId) {
        Boolean exists = adrService.existsByPatientId(patientId);
        return ResponseEntity.ok(exists);
    }

    /**
     * 清空所有ADR记录（谨慎使用）
     */
    @DeleteMapping("/truncate")
    public ResponseEntity<?> truncateTable() {
        int result = adrService.truncateTable();
        return ResponseEntity.ok(result);
    }
}