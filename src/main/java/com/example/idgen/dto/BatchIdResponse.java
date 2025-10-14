package com.example.idgen.dto;


import java.util.List;

/**
 * 批量ID生成响应DTO
 * 
 * @author ID Generator Team
 */
public class BatchIdResponse {
    
    private List<Long> ids;
    
    private int count;
    
    private long timestamp;
    
    private int workerId;
    
    /**
     * 无参构造函数
     */
    public BatchIdResponse() {
    }
    
    /**
     * 构造函数
     * 
     * @param ids ID列表
     * @param workerId 节点ID
     */
    public BatchIdResponse(List<Long> ids, int workerId) {
        this.ids = ids;
        this.count = ids.size();
        this.timestamp = System.currentTimeMillis();
        this.workerId = workerId;
    }
    
    // Getters and Setters
    
    public List<Long> getIds() {
        return ids;
    }
    
    public void setIds(List<Long> ids) {
        this.ids = ids;
    }
    
    public int getCount() {
        return count;
    }
    
    public void setCount(int count) {
        this.count = count;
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

