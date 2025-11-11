package com.expensetracker.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/health")
@RequiredArgsConstructor
public class HealthController {

    private final MongoTemplate mongoTemplate;

    @GetMapping
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Test MongoDB connection by getting collection names
            // This will throw an exception if MongoDB is not connected
            mongoTemplate.getCollectionNames();
            
            response.put("status", "UP");
            response.put("database", "Connected");
            response.put("message", "MongoDB connection is healthy");
            log.info("Health check passed - MongoDB connection is active");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "DOWN");
            response.put("database", "Disconnected");
            response.put("error", e.getMessage());
            log.error("Health check failed - MongoDB connection error: {}", e.getMessage());
            
            return ResponseEntity.status(503).body(response);
        }
    }
}

