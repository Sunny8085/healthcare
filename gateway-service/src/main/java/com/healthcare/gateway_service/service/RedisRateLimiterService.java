package com.healthcare.gateway_service.service;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisRateLimiterService {
	
	private static final Logger logger = LogManager.getLogger(RedisRateLimiterService.class);
	private final StringRedisTemplate redisTemplate;
    private static final int LIMIT = 1000; // requests per minute
    
    public RedisRateLimiterService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }
    
    
    public boolean isAllowed(String serviceName) {
        String redisKey = "rate-limit:" + serviceName;
        Long count = redisTemplate.opsForValue().increment(redisKey);

        logger.info("start counting for service: {} , count -> {}", redisKey, count);
        if (count == 1) {
            // first request in this window → set expiration 60 seconds
            redisTemplate.expire(redisKey, Duration.ofMinutes(1));
        }

        return count <= LIMIT;
    }
	
}
