package com.jagath.bitly.service;

import com.jagath.bitly.exception.RateLimitException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.util.concurrent.TimeUnit;
@Service
public class RateLimiterService {
    @Autowired
    private StringRedisTemplate redisTemplate;

    private static final int MAX_REQUESTS = 10;
    private static final int WINDOW_IN_SECONDS = 60;

    public void checkRateLimit(String ipAddress) {
        String key = "rate:" + ipAddress;

        // 1. Atomically increment the counter in Redis
        Long currentCount = redisTemplate.opsForValue().increment(key);

        // 2. Set expiration ONLY on the very first click of the window
        if (currentCount != null && currentCount == 1) {
            redisTemplate.expire(key, WINDOW_IN_SECONDS, TimeUnit.SECONDS);
            }

        // 3. The Guard Check: If they cross the line, raise the defensive flag!
        if (currentCount != null && currentCount > MAX_REQUESTS) {
            throw new RateLimitException("Rate limit exceeded! You can only click 10 times per minute.");
            }
        }
    }

