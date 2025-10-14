package com.example.idgen.health;

import com.example.idgen.core.SnowflakeIdGenerator;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

/**
 * ID生成器健康检查指示器
 * 
 * @author ID Generator Team
 */
@Component
public class IdGeneratorHealthIndicator implements HealthIndicator {
    
    private final SnowflakeIdGenerator generator;
    
    public IdGeneratorHealthIndicator(SnowflakeIdGenerator generator) {
        this.generator = generator;
    }
    
    @Override
    public Health health() {
        try {
            // 尝试生成一个ID来验证生成器是否正常工作
            long testId = generator.nextId();
            
            return Health.up()
                .withDetail("status", "ID generator is working")
                .withDetail("workerId", generator.getWorkerId())
                .withDetail("epoch", generator.getEpoch())
                .withDetail("testId", testId)
                .build();
        } catch (Exception e) {
            return Health.down()
                .withDetail("status", "ID generator failed")
                .withDetail("error", e.getMessage())
                .withException(e)
                .build();
        }
    }
}

