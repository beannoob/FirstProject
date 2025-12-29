package org.example.dto;

import java.util.List;

/**
 * 分页查询结果DTO
 */
public class PageResult<T> {
    
    /** 数据列表 */
    private List<T> data;
    
    /** 总记录数 */
    private Long total;
    
    /** 当前页码 */
    private Integer page;
    
    /** 每页记录数 */
    private Integer pageSize;
    
    /** 总页数 */
    private Integer totalPages;
    
    public PageResult() {
    }
    
    public PageResult(List<T> data, Long total, Integer page, Integer pageSize) {
        this.data = data;
        this.total = total;
        this.page = page;
        this.pageSize = pageSize;
        this.totalPages = (int) Math.ceil((double) total / pageSize);
    }
    
    /**
     * 创建分页结果
     */
    public static <T> PageResult<T> of(List<T> data, Long total, Integer page, Integer pageSize) {
        return new PageResult<>(data, total, page, pageSize);
    }
    
    // Getters and Setters
    public List<T> getData() {
        return data;
    }
    
    public void setData(List<T> data) {
        this.data = data;
    }
    
    public Long getTotal() {
        return total;
    }
    
    public void setTotal(Long total) {
        this.total = total;
        if (total != null && pageSize != null && pageSize > 0) {
            this.totalPages = (int) Math.ceil((double) total / pageSize);
        }
    }
    
    public Integer getPage() {
        return page;
    }
    
    public void setPage(Integer page) {
        this.page = page;
    }
    
    public Integer getPageSize() {
        return pageSize;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        if (total != null && pageSize != null && pageSize > 0) {
            this.totalPages = (int) Math.ceil((double) total / pageSize);
        }
    }
    
    public Integer getTotalPages() {
        return totalPages;
    }
    
    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }
    
    /**
     * 是否有上一页
     */
    public boolean hasPrevious() {
        return page != null && page > 1;
    }
    
    /**
     * 是否有下一页
     */
    public boolean hasNext() {
        return totalPages != null && page != null && page < totalPages;
    }
}

