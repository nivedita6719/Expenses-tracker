package com.expensetracker.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

/**
 * MongoDB connection verification component.
 * Spring Boot auto-configures MongoDB connection based on application.properties.
 * This component just logs the connection status on startup.
 */
@Slf4j
@Component
public class MongoConfig {

    private final MongoTemplate mongoTemplate;

    @Value("${spring.data.mongodb.database}")
    private String databaseName;

    public MongoConfig(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @EventListener(ContextRefreshedEvent.class)
    public void verifyMongoConnection() {
        try {
            // Test MongoDB connection by getting collection names
            // This will throw an exception if MongoDB is not connected
            mongoTemplate.getCollectionNames();
            log.info("✓ MongoDB connection verified successfully!");
            log.info("✓ Connected to database: {}", databaseName);
        } catch (Exception e) {
            log.error("✗ MongoDB connection failed: {}", e.getMessage());
            throw new RuntimeException("Failed to connect to MongoDB", e);
        }
    }
}

