package com.fashion.shop.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@DisplayName("Redis 연결 테스트")
public class RedisConnectionTest {

    @Autowired
    RedisTemplate<String, String> redisTemplate;

    @AfterEach
    void tearDown(){
        redisTemplate.delete("test-key");
    }

    @Test
    @DisplayName("RedisTemplate이 정상적으로 주입된다.")
    void RedisTemplate이_주입된다(){
        assertThat(redisTemplate).isNotNull();
    }

    @Test
    @DisplayName("Redis에 데이터를 저장하고 조회할 수 있다.")
    void Redis에_데이터를_저장하고_조회할_수_있다(){
        String key = "test-key";
        String value = "test-value";
        
        ValueOperations<String,String> ops = redisTemplate.opsForValue();

        ops.set(key, value);
        
        String retrieved = ops.get(key);

        assertThat(retrieved).isEqualTo(value);
    }

    @Test
    @DisplayName("Redis에서 데이터를 삭제할 수 있다.")
    void Redis에서_데이터를_삭제할_수_있다(){
        String key = "test-key";
        String value = "test-value";

        ValueOperations<String,String> ops = redisTemplate.opsForValue();
        
        ops.set(key, value);

        Boolean deleted = redisTemplate.delete(key);
        String retrieved = ops.get(key);

        assertThat(deleted).isTrue();
        assertThat(retrieved).isNull();
    }

    @Test
    @DisplayName("TTL을 설정하여 데이터를 저장할 수 있다.")
    void TTL을_설정하여_데이터를_저장할_수_있다(){
        String key = "test-key";
        String value = "test-value";
        ValueOperations<String,String> ops = redisTemplate.opsForValue();

        ops.set(key, value, 10 ,TimeUnit.SECONDS);
        Long ttl = redisTemplate.getExpire(key, TimeUnit.SECONDS);

        assertThat(ttl).isGreaterThan(0L);
        assertThat(ttl).isLessThanOrEqualTo(10L);
    }

    @Test
    @DisplayName("Redis 서버 연결을 확인할 수 있다.")
    void Redis_서버_연결을_확인할_수_있다(){
        String pong = redisTemplate.getConnectionFactory().getConnection().ping();

        assertThat(pong).isEqualTo("PONG");
    }
}
