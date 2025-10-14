package com.example.idgen.controller;

import com.example.idgen.dto.BatchIdResponse;
import com.example.idgen.dto.IdResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ID生成器Controller集成测试
 * 
 * @author ID Generator Team
 */
@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    classes = {
        com.example.idgen.IdGeneratorApplication.class
    },
    properties = {
        "spring.autoconfigure.exclude=springfox.documentation.swagger2.configuration.Swagger2DocumentationConfiguration"
    }
)
@DisplayName("ID生成器API集成测试")
class IdGeneratorControllerTest {
    
    @LocalServerPort
    private int port;
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    private String getBaseUrl() {
        return "http://localhost:" + port + "/api/v1";
    }
    
    @Test
    @DisplayName("应该成功生成单个ID")
    void shouldGenerateSingleId() {
        ResponseEntity<IdResponse> response = restTemplate.getForEntity(
            getBaseUrl() + "/id",
            IdResponse.class
        );
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        
        IdResponse body = response.getBody();
        assertTrue(body.getId() > 0);
        assertTrue(body.getTimestamp() > 0);
        assertTrue(body.getWorkerId() >= 0);
    }
    
    @Test
    @DisplayName("应该成功批量生成ID")
    void shouldGenerateBatchIds() {
        int count = 50;
        ResponseEntity<BatchIdResponse> response = restTemplate.getForEntity(
            getBaseUrl() + "/id/batch?count=" + count,
            BatchIdResponse.class
        );
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        
        BatchIdResponse body = response.getBody();
        assertNotNull(body.getIds());
        assertEquals(count, body.getIds().size());
        assertEquals(count, body.getCount());
        assertTrue(body.getWorkerId() >= 0);
        
        // 验证ID唯一性
        long distinctCount = body.getIds().stream().distinct().count();
        assertEquals(count, distinctCount, "所有ID应该唯一");
    }
    
    @Test
    @DisplayName("应该使用默认count参数")
    void shouldUseDefaultCountParameter() {
        ResponseEntity<BatchIdResponse> response = restTemplate.getForEntity(
            getBaseUrl() + "/id/batch",
            BatchIdResponse.class
        );
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        
        BatchIdResponse body = response.getBody();
        assertEquals(10, body.getCount(), "默认应该生成10个ID");
    }
    
    @Test
    @DisplayName("应该拒绝无效的count参数（太小）")
    void shouldRejectInvalidCountTooSmall() {
        ResponseEntity<String> response = restTemplate.getForEntity(
            getBaseUrl() + "/id/batch?count=0",
            String.class
        );
        
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }
    
    @Test
    @DisplayName("应该拒绝无效的count参数（太大）")
    void shouldRejectInvalidCountTooLarge() {
        ResponseEntity<String> response = restTemplate.getForEntity(
            getBaseUrl() + "/id/batch?count=1001",
            String.class
        );
        
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }
    
    @Test
    @DisplayName("连续生成的ID应该递增")
    void consecutiveIdsShouldBeIncreasing() {
        ResponseEntity<IdResponse> response1 = restTemplate.getForEntity(
            getBaseUrl() + "/id",
            IdResponse.class
        );
        
        ResponseEntity<IdResponse> response2 = restTemplate.getForEntity(
            getBaseUrl() + "/id",
            IdResponse.class
        );
        
        assertEquals(HttpStatus.OK, response1.getStatusCode());
        assertEquals(HttpStatus.OK, response2.getStatusCode());
        
        long id1 = response1.getBody().getId();
        long id2 = response2.getBody().getId();
        
        assertTrue(id2 > id1, "第二个ID应该大于第一个ID");
    }
}

