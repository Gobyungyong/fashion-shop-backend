package com.fashion.shop.controller;

import org.junit.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HealthCheckController.class)
@DisplayName("Health Check API 테스트")
public class HealthCheckControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RedisTemplate<String,String> redisTemplate;

    @MockitoBean
    private ValueOperations<String,String> valueOperations;

    @Test
    @DisplayName("GET /api/v1/health - 성공")
    void health_check_성공() throws Exception {
        given(redisTemplate.opsForValue()).willReturn(valueOperations);
        given(valueOperations.get(anyString())).willReturn("OK");

        mockMvc.perform(get("/api/v1/health"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.database").value("Connected"))
                .andExpect(jsonPath("$.redis").value("Connected"));
    }

    @Test
    @DisplayName("GET /api/v1/health - Redis 연결 실패")
    void health_check_redis_실패() throws Exception {
        given(redisTemplate.opsForValue()).willReturn(valueOperations);
        given(valueOperations.get(anyString())).willThrow(new RuntimeException("Redis connection failed"));

        mockMvc.perform(get("/api/v1/health"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath( "$.status").value("UP"))
                .andExpect(jsonPath( "$.database").value("Connected"))
                .andExpect(jsonPath( "$.redis").value("Disconnected"));
    }
}
