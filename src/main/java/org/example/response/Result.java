package org.example.response;

import java.time.LocalDateTime;

/**
 * 企业级统一响应结果类
 * @param <T> 数据类型
 */
public class Result<T> {
    
    // 响应状态
    private boolean success;
    private String message;
    private T data;
    
    // 企业级扩展字段
    private String code;        // 业务错误码
    private String timestamp;   // 时间戳
    private String traceId;     // 链路追踪ID
    private Object metadata;    // 元数据（如分页信息）
    
    // 私有构造函数
    private Result(boolean success, String message, T data, String code) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.code = code;
        this.timestamp = LocalDateTime.now().toString();
    }
    
    // ========== 静态工厂方法 ==========
    
    /**
     * 成功响应
     */
    public static <T> Result<T> success() {
        return new Result<>(true, "操作成功", null, "200");
    }
    
    public static <T> Result<T> success(T data) {
        return new Result<>(true, "操作成功", data, "200");
    }
    
    public static <T> Result<T> success(T data, String message) {
        return new Result<>(true, message, data, "200");
    }
    
    public static <T> Result<T> success(T data, String message, String code) {
        return new Result<>(true, message, data, code);
    }
    
    /**
     * 失败响应
     */
    public static <T> Result<T> error(String message) {
        return new Result<>(false, message, null, "500");
    }
    
    public static <T> Result<T> error(String message, String code) {
        return new Result<>(false, message, null, code);
    }
    
    public static <T> Result<T> error(String message, T data, String code) {
        return new Result<>(false, message, data, code);
    }
    
    /**
     * 参数错误
     */
    public static <T> Result<T> badRequest(String message) {
        return new Result<>(false, message, null, "400");
    }
    
    /**
     * 未找到
     */
    public static <T> Result<T> notFound(String message) {
        return new Result<>(false, message, null, "404");
    }
    
    /**
     * 未授权
     */
    public static <T> Result<T> unauthorized(String message) {
        return new Result<>(false, message, null, "401");
    }
    
    /**
     * 禁止访问
     */
    public static <T> Result<T> forbidden(String message) {
        return new Result<>(false, message, null, "403");
    }
    
    // ========== Getter和Setter ==========
    
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public String getTraceId() { return traceId; }
    public void setTraceId(String traceId) { this.traceId = traceId; }
    public Object getMetadata() { return metadata; }
    public void setMetadata(Object metadata) { this.metadata = metadata; }
}