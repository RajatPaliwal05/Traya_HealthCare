package com.traya.onboarding.dbfw;

import com.traya.onboarding.connector.RedisConnector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import redis.clients.jedis.JedisPool;

@Component
public class RedisDb {
    private final JedisPool jedisPool;

    @Autowired
    public RedisDb(RedisConnector redisConnector) {
        this.jedisPool = redisConnector.getJedisPool();
    }

    // TODO: Implement Redis operations (e.g., set, get, delete) using jedisPool

}
