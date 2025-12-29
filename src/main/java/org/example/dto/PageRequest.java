package org.example.dto;

import java.time.LocalDateTime;

/**
 * 分页查询请求DTO
 */
public class PageRequest {
    
    /** 当前页码，从1开始 */
    private Integer page = 1;
    
    /** 每页记录数 */
    private Integer pageSize = 10;
    
    /** 关键词搜索（药品名称或患者编号） */
    private String keyword;
    
    /** 开始日期 */
    private LocalDateTime startDate;
    
    /** 结束日期 */
    private LocalDateTime endDate;
    
    /** 排序字段 */
    private String sortField;
    
    /** 排序方向：ASC 或 DESC */
    private String sortOrder = "DESC";
    
    public PageRequest() {
    }
    
    public PageRequest(Integer page, Integer pageSize) {
        this.page = page != null && page > 0 ? page : 1;
        this.pageSize = pageSize != null && pageSize > 0 ? pageSize : 10;
    }
    
    /**
     * 获取偏移量（用于SQL LIMIT）
     */
    public Integer getOffset() {
        return (page - 1) * pageSize;
    }
    
    /**
     * 获取限制数量（用于SQL LIMIT）
     */
    public Integer getLimit() {
        return pageSize;
    }
    
    // Getters and Setters
    public Integer getPage() {
        return page;
    }
    
    public void setPage(Integer page) {
        this.page = page != null && page > 0 ? page : 1;
    }
    
    public Integer getPageSize() {
        return pageSize;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize != null && pageSize > 0 ? pageSize : 10;
    }
    
    public String getKeyword() {
        return keyword;
    }
    
    public void setKeyword(String keyword) {
        this.keyword = keyword != null && keyword.trim().isEmpty() ? null : keyword;
    }
    
    public LocalDateTime getStartDate() {
        return startDate;
    }
    
    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }
    
    public LocalDateTime getEndDate() {
        return endDate;
    }
    
    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }
    
    public String getSortField() {
        return sortField;
    }
    
    public void setSortField(String sortField) {
        this.sortField = sortField;
    }
    
    public String getSortOrder() {
        return sortOrder;
    }
    
    public void setSortOrder(String sortOrder) {
        if (sortOrder != null && ("ASC".equalsIgnoreCase(sortOrder) || "DESC".equalsIgnoreCase(sortOrder))) {
            this.sortOrder = sortOrder.toUpperCase();
        } else {
            this.sortOrder = "DESC";
        }
    }
}

