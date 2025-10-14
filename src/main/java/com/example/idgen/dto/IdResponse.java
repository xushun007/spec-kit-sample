package com.example.idgen.dto;


/**
 * ID生成响应DTO
 * 
 * @author ID Generator Team
 */
public class IdResponse {
    
    private long id;
    
    private long timestamp;
    
    private int workerId;
    
    /**
     * 无参构造函数
     */
    public IdResponse() {
    }
    
    /**
     * 构造函数
     * 
     * @param id 生成的ID
     * @param timestamp 生成时间戳
     * @param workerId 节点ID
     */
    public IdResponse(long id, long timestamp, int workerId) {
        this.id = id;
        this.timestamp = timestamp;
        this.workerId = workerId;
    }
    
    // Getters and Setters
    
    public long getId() {
        return id;
    }
    
    public void setId(long id) {
        this.id = id;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
    
    public int getWorkerId() {
        return workerId;
    }
    
    public void setWorkerId(int workerId) {
        this.workerId = workerId;
    }
}

