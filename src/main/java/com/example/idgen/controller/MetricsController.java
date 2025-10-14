package com.example.idgen.controller;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 监控指标Controller
 * 
 * @author ID Generator Team
 */
@RestController
@RequestMapping("/api/v1")
public class MetricsController {
    
    private final MeterRegistry meterRegistry;
    
    public MetricsController(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }
    
    /**
     * 获取ID生成器指标
     * 
     * @return 指标响应
     */
    @GetMapping("/metrics")
    public ResponseEntity<Map<String, Object>> getMetrics() {
        Map<String, Object> metrics = new HashMap<>();
        
        // 获取ID生成总数
        Counter generatedCounter = meterRegistry.find("id.generated.total").counter();
        if (generatedCounter != null) {
            metrics.put("totalIdsGenerated", (long) generatedCounter.count());
        } else {
            metrics.put("totalIdsGenerated", 0L);
        }
        
        // 获取错误总数
        Counter errorCounter = meterRegistry.find("id.generation.errors").counter();
        if (errorCounter != null) {
            metrics.put("totalErrors", (long) errorCounter.count());
        } else {
            metrics.put("totalErrors", 0L);
        }
        
        // 获取平均生成时间
        Timer generationTimer = meterRegistry.find("id.generation.duration").timer();
        if (generationTimer != null) {
            metrics.put("averageGenerationTimeMs", generationTimer.mean(java.util.concurrent.TimeUnit.MILLISECONDS));
            metrics.put("maxGenerationTimeMs", generationTimer.max(java.util.concurrent.TimeUnit.MILLISECONDS));
            metrics.put("totalRequests", generationTimer.count());
        } else {
            metrics.put("averageGenerationTimeMs", 0.0);
            metrics.put("maxGenerationTimeMs", 0.0);
            metrics.put("totalRequests", 0L);
        }
        
        return ResponseEntity.ok(metrics);
    }
}

