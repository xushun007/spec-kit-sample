package com.example.idgen.core;

import com.example.idgen.exception.ClockRollbackException;
import com.example.idgen.exception.IdGenerationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Snowflake分布式ID生成器
 * 
 * ID结构 (64位):
 * 0 - 0000000000 0000000000 0000000000 0000000000 0 - 00000 00000 - 000000000000
 * |   |                                               |               |
 * |   |--- 41位时间戳(毫秒)                            |--- 10位节点ID   |--- 12位序列号
 * |--- 1位符号位(始终为0)
 * 
 * @author ID Generator Team
 */
public class SnowflakeIdGenerator {
    
    private static final Logger log = LoggerFactory.getLogger(SnowflakeIdGenerator.class);
    
    // 时间戳、节点ID、序列号的位数
    private static final long WORKER_ID_BITS = 10L;
    private static final long SEQUENCE_BITS = 12L;
    
    // 最大值
    private static final long MAX_WORKER_ID = ~(-1L << WORKER_ID_BITS);  // 1023
    private static final long MAX_SEQUENCE = ~(-1L << SEQUENCE_BITS);    // 4095
    
    // 位移量
    private static final long WORKER_ID_SHIFT = SEQUENCE_BITS;  // 12
    private static final long TIMESTAMP_SHIFT = SEQUENCE_BITS + WORKER_ID_BITS;  // 22
    
    // 配置参数
    private final long workerId;
    private final long epoch;
    private final boolean waitOnClockRollback;
    private final long maxWaitMillis;
    
    // 运行时状态
    private long sequence = 0L;
    private long lastTimestamp = -1L;
    
    /**
     * 构造函数
     * 
     * @param workerId 节点ID (0-1023)
     * @param epoch 起始时间戳（毫秒）
     * @param waitOnClockRollback 时钟回拨时是否等待
     * @param maxWaitMillis 最大等待时间（毫秒）
     */
    public SnowflakeIdGenerator(int workerId, long epoch, 
                                 boolean waitOnClockRollback, int maxWaitMillis) {
        if (workerId < 0 || workerId > MAX_WORKER_ID) {
            throw new IllegalArgumentException(
                String.format("Worker ID must be between 0 and %d", MAX_WORKER_ID));
        }
        
        this.workerId = workerId;
        this.epoch = epoch;
        this.waitOnClockRollback = waitOnClockRollback;
        this.maxWaitMillis = maxWaitMillis;
        
        log.info("SnowflakeIdGenerator initialized: workerId={}, epoch={}, " +
                 "waitOnClockRollback={}, maxWaitMillis={}", 
                 workerId, epoch, waitOnClockRollback, maxWaitMillis);
    }
    
    /**
     * 生成下一个唯一ID
     * 
     * @return 64位唯一ID
     * @throws RuntimeException 时钟回拨异常
     */
    public synchronized long nextId() {
        long timestamp = System.currentTimeMillis();
        
        // 时钟回拨检测
        if (timestamp < lastTimestamp) {
            long offset = lastTimestamp - timestamp;
            
            if (waitOnClockRollback && offset <= maxWaitMillis) {
                try {
                    log.warn("Clock moved backwards by {}ms, waiting for recovery", offset);
                    Thread.sleep(offset);
                    timestamp = System.currentTimeMillis();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IdGenerationException("Interrupted while waiting for clock recovery", e);
                }
            } else {
                log.error("Clock moved backwards by {}ms, refusing to generate ID", offset);
                throw new ClockRollbackException(offset);
            }
        }
        
        // 同一毫秒内
        if (timestamp == lastTimestamp) {
            sequence = (sequence + 1) & MAX_SEQUENCE;
            if (sequence == 0) {
                // 序列号耗尽，等待下一毫秒
                timestamp = waitNextMillis(lastTimestamp);
            }
        } else {
            // 新的毫秒，序列号重置为0
            sequence = 0;
        }
        
        lastTimestamp = timestamp;
        
        // 组装ID: 时间戳 | 节点ID | 序列号
        return ((timestamp - epoch) << TIMESTAMP_SHIFT)
             | (workerId << WORKER_ID_SHIFT)
             | sequence;
    }
    
    /**
     * 等待直到下一毫秒
     * 
     * @param lastTimestamp 最后的时间戳
     * @return 新的时间戳
     */
    private long waitNextMillis(long lastTimestamp) {
        long timestamp = System.currentTimeMillis();
        while (timestamp <= lastTimestamp) {
            timestamp = System.currentTimeMillis();
        }
        return timestamp;
    }
    
    /**
     * 获取节点ID
     */
    public long getWorkerId() {
        return workerId;
    }
    
    /**
     * 获取起始时间戳
     */
    public long getEpoch() {
        return epoch;
    }
}

