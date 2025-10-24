package com.fashion.shop.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("health")
@RequiredArgsConstructor
public class HealthCheckController {

    private final RedisTemplate<String,Object> redisTemplate;

    @GetMapping()
    public Map<String,Object> healthCheck() {
        Map<String,Object> health = new HashMap<>();
        health.put("Status","UP" );
        health.put("timestamp",LocalDateTime.now());

        try {
            String testKey = "health:check";
            String testValue = "OK";

            redisTemplate.opsForValue().set(testKey, testValue);
            String result = (String)redisTemplate.opsForValue().get(testKey);

            health.put("redis", "Connected");
            health.put("redis_test", result);
        } catch (Exception e) {
            health.put("redis","Error:" + e.getMessage());
        }

        return health;
    }
    
}
