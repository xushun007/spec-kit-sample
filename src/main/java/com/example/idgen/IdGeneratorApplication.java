package com.example.idgen;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Snowflake ID生成器应用主类
 * 
 * @author ID Generator Team
 */
@SpringBootApplication
public class IdGeneratorApplication {
    
    /**
     * 应用入口
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(IdGeneratorApplication.class, args);
    }
}

