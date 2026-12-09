package com.daisy.lotterysystem;

import com.daisy.lotterysystem.common.utils.RedisUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;

@SpringBootTest
public class RedisTest {
//    @Autowired
//    private StringRedisTemplate stringRedisTemplate = new StringRedisTemplate();
//
//    @Test
//    void redisTest(){
//        stringRedisTemplate.opsForValue().set("k1","v1");
//        System.out.println("从redis中获取值："+stringRedisTemplate.opsForValue().get("k1"));
//    }

    @Autowired
    private RedisUtil redisUtil;
    @Test
    void redisUtilTest(){
        redisUtil.set("key1","value1");
        System.out.println("从redis中获取值："+redisUtil.get("key1"));
        System.out.println(redisUtil.hasKey("key2"));
        redisUtil.set("k3","v3",10L);
        System.out.println("从redis中获取值："+redisUtil.get("k3"));

    }



}
