package com.example.idgen.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

/**
 * Snowflake ID生成器配置属性
 * 
 * @author ID Generator Team
 */
@ConfigurationProperties(prefix = "snowflake")
@Validated
public class SnowflakeProperties {
    
    /**
     * 节点ID (0-1023)
     */
    @NotNull(message = "Worker ID must not be null")
    @Min(value = 0, message = "Worker ID must be between 0 and 1023")
    @Max(value = 1023, message = "Worker ID must be between 0 and 1023")
    private Integer workerId;
    
    /**
     * 起始时间戳（毫秒）
     * 默认: 2025-01-01 00:00:00 UTC
     */
    private Long epoch = 1704067200000L;
    
    /**
     * 时钟回拨时是否等待恢复
     * 默认: false (直接抛出异常)
     */
    private boolean waitOnClockRollback = false;
    
    /**
     * 时钟回拨最大等待时间（毫秒）
     * 默认: 5000ms (5秒)
     */
    @Min(value = 0, message = "Max wait millis must be non-negative")
    @Max(value = 60000, message = "Max wait millis must not exceed 60 seconds")
    private int maxWaitMillis = 5000;
    
    // Getters and Setters
    
    public Integer getWorkerId() {
        return workerId;
    }
    
    public void setWorkerId(Integer workerId) {
        this.workerId = workerId;
    }
    
    public Long getEpoch() {
        return epoch;
    }
    
    public void setEpoch(Long epoch) {
        this.epoch = epoch;
    }
    
    public boolean isWaitOnClockRollback() {
        return waitOnClockRollback;
    }
    
    public void setWaitOnClockRollback(boolean waitOnClockRollback) {
        this.waitOnClockRollback = waitOnClockRollback;
    }
    
    public int getMaxWaitMillis() {
        return maxWaitMillis;
    }
    
    public void setMaxWaitMillis(int maxWaitMillis) {
        this.maxWaitMillis = maxWaitMillis;
    }
}

