package com.monitoring.system.events.service;

import com.monitoring.system.events.config.RedisConfig;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class EventService {

    private final StringRedisTemplate redisTemplate;
    private final Counter eventsProcessed;



    public EventService(StringRedisTemplate redisTemplate, MeterRegistry registry) {
        this.redisTemplate = redisTemplate;
        this.eventsProcessed = Counter.builder("events.processed")
                .description("Total events processed")
                .tag("service", "events") // optional
                .register(registry);
    }

    public void publish(String json) {
        try {
            redisTemplate.convertAndSend(RedisConfig.CHANNEL, json);
            eventsProcessed.increment();
        } catch (Exception e) {
            System.out.println("exception in incrementing");
        }
    }
}
