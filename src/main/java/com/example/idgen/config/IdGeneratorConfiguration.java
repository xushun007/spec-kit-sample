package com.example.idgen.config;

import com.example.idgen.core.SnowflakeIdGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ID生成器Spring配置类
 * 
 * @author ID Generator Team
 */
@Configuration
@EnableConfigurationProperties(SnowflakeProperties.class)
public class IdGeneratorConfiguration {
    
    private static final Logger log = LoggerFactory.getLogger(IdGeneratorConfiguration.class);
    
    /**
     * 创建SnowflakeIdGenerator Bean
     * 
     * @param properties Snowflake配置属性
     * @return SnowflakeIdGenerator实例
     */
    @Bean
    public SnowflakeIdGenerator snowflakeIdGenerator(SnowflakeProperties properties) {
        log.info("Creating SnowflakeIdGenerator with workerId={}", properties.getWorkerId());
        
        return new SnowflakeIdGenerator(
            properties.getWorkerId(),
            properties.getEpoch(),
            properties.isWaitOnClockRollback(),
            properties.getMaxWaitMillis()
        );
    }
}

