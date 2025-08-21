package com.example.demo.config;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class to enable Spring's annotation-driven cache management.
 * This class enables caching support in the application (e.g., with Redis).
 */
@Configuration
@EnableCaching
public class RedisConfig {
    // No additional configuration required for basic caching enablement.
}
