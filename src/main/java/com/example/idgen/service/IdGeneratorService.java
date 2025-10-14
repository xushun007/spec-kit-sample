package com.example.idgen.service;

import com.example.idgen.core.SnowflakeIdGenerator;
import com.example.idgen.dto.BatchIdResponse;
import com.example.idgen.dto.IdResponse;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * ID生成服务
 * 
 * @author ID Generator Team
 */
@Service
public class IdGeneratorService {
    
    private static final Logger log = LoggerFactory.getLogger(IdGeneratorService.class);
    
    private final SnowflakeIdGenerator generator;
    private final Counter idGeneratedCounter;
    private final Counter idGenerationErrorCounter;
    private final Timer idGenerationTimer;
    
    /**
     * 构造函数
     * 
     * @param generator Snowflake ID生成器
     * @param meterRegistry Micrometer注册表
     */
    public IdGeneratorService(SnowflakeIdGenerator generator, MeterRegistry meterRegistry) {
        this.generator = generator;
        
        // 初始化指标
        this.idGeneratedCounter = Counter.builder("id.generated.total")
            .description("Total number of IDs generated")
            .register(meterRegistry);
        
        this.idGenerationErrorCounter = Counter.builder("id.generation.errors")
            .description("Total number of ID generation errors")
            .register(meterRegistry);
        
        this.idGenerationTimer = Timer.builder("id.generation.duration")
            .description("ID generation duration")
            .register(meterRegistry);
    }
    
    /**
     * 生成单个ID
     * 
     * @return ID响应
     */
    public IdResponse generateId() {
        return idGenerationTimer.record(() -> {
            try {
                long id = generator.nextId();
                idGeneratedCounter.increment();
                
                log.debug("Generated ID: {}", id);
                
                return new IdResponse(
                    id,
                    System.currentTimeMillis(),
                    (int) generator.getWorkerId()
                );
            } catch (Exception e) {
                idGenerationErrorCounter.increment();
                log.error("Failed to generate ID", e);
                throw e;
            }
        });
    }
    
    /**
     * 批量生成ID
     * 
     * @param count 生成数量
     * @return 批量ID响应
     */
    public BatchIdResponse generateBatchIds(int count) {
        return idGenerationTimer.record(() -> {
            try {
                List<Long> ids = new ArrayList<>(count);
                
                for (int i = 0; i < count; i++) {
                    ids.add(generator.nextId());
                }
                
                idGeneratedCounter.increment(count);
                
                log.debug("Generated {} IDs in batch", count);
                
                return new BatchIdResponse(ids, (int) generator.getWorkerId());
            } catch (Exception e) {
                idGenerationErrorCounter.increment();
                log.error("Failed to generate batch IDs", e);
                throw e;
            }
        });
    }
    
    /**
     * 获取生成器信息
     * 
     * @return 节点ID
     */
    public int getWorkerId() {
        return (int) generator.getWorkerId();
    }
}

