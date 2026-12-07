package com.daisy.lotterysystem;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;

@SpringBootTest
public class RedisTest {
    @Autowired
    private StringRedisTemplate stringRedisTemplate = new StringRedisTemplate();

    @Test
    void redisTest(){
        stringRedisTemplate.opsForValue().set("k1","v1");
        System.out.println("从redis中获取值："+stringRedisTemplate.opsForValue().get("k1"));
    }



}
