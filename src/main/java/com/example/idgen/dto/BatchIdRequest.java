package com.example.idgen.dto;


import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

/**
 * 批量ID生成请求DTO
 * 
 * @author ID Generator Team
 */
public class BatchIdRequest {
    
    @Min(value = 1, message = "Count must be at least 1")
    @Max(value = 1000, message = "Count must not exceed 1000")
    private int count;
    
    /**
     * 无参构造函数
     */
    public BatchIdRequest() {
    }
    
    /**
     * 构造函数
     * 
     * @param count 批量数量
     */
    public BatchIdRequest(int count) {
        this.count = count;
    }
    
    // Getters and Setters
    
    public int getCount() {
        return count;
    }
    
    public void setCount(int count) {
        this.count = count;
    }
}

