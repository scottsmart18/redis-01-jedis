package com.davidniu;

import com.davidniu.pojo.User;
import com.davidniu.utils.RedisUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;


@SpringBootTest
class Redis02SpringbootApplicationTests {
    @Autowired
    @Qualifier("redisTemplate")
    private RedisTemplate redisTemplate;

    @Autowired
    private RedisUtil redisUtil;

    @Test
    void testRedisUtil() {
        redisUtil.set("name", "david-niu");
        System.out.println(redisUtil.get("name"));
    }

    //@Autowired
    //private LettuceConnectionFactory redisConnectionFactory;

    @Test
    void contextLoads() {
        redisTemplate.opsForValue().set("name","david");
//        RedisConnection connection = redisTemplate.getConnectionFactory().getConnection();
//        connection.flushDb();
//        connection.flushAll();
        System.out.println(redisTemplate.opsForValue().get("name"));
    }
    @Test
    void testRedis() throws JsonProcessingException {
        User user = new User("david", 18);
        String userJson = new ObjectMapper().writeValueAsString(user);
        //redisTemplate.opsForValue().set("user", userJson);
        redisTemplate.opsForValue().set("user", user);
        System.out.println(redisTemplate.opsForValue().get("user"));
    }

}
