package com.dd.biltlyclone.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class UrlCounterService {
    private static final String COUNTER_KEY = "url:counter";

    private final StringRedisTemplate redisTemplate;

    public UrlCounterService(StringRedisTemplate redisTemplate){
        this.redisTemplate = redisTemplate;
    }

    public long getNextId(){
        return redisTemplate.opsForValue().increment(COUNTER_KEY);
    }
}
