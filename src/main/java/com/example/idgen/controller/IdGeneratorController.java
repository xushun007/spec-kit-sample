package com.example.idgen.controller;

import com.example.idgen.dto.BatchIdResponse;
import com.example.idgen.dto.IdResponse;
import com.example.idgen.service.IdGeneratorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

/**
 * ID生成器REST Controller
 * 
 * @author ID Generator Team
 */
@RestController
@RequestMapping("/api/v1")
@Validated
public class IdGeneratorController {
    
    private static final Logger log = LoggerFactory.getLogger(IdGeneratorController.class);
    
    private final IdGeneratorService idGeneratorService;
    
    /**
     * 构造函数
     * 
     * @param idGeneratorService ID生成服务
     */
    public IdGeneratorController(IdGeneratorService idGeneratorService) {
        this.idGeneratorService = idGeneratorService;
    }
    
    /**
     * 生成单个唯一ID
     * 
     * @return ID响应
     */
    @GetMapping(value = "/id", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IdResponse> generateId() {
        log.debug("Received request to generate single ID");
        IdResponse response = idGeneratorService.generateId();
        return ResponseEntity.ok(response);
    }
    
    /**
     * 批量生成唯一ID
     * 
     * @param count 生成数量（1-1000）
     * @return 批量ID响应
     */
    @GetMapping(value = "/id/batch", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<BatchIdResponse> generateBatchIds(
            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Count must be at least 1")
            @Max(value = 1000, message = "Count must not exceed 1000")
            int count) {
        log.debug("Received request to generate {} IDs", count);
        BatchIdResponse response = idGeneratorService.generateBatchIds(count);
        return ResponseEntity.ok(response);
    }
}
