package com.monitoring.system.events.controller;

import com.monitoring.system.events.service.RedisSubscriber;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;

@RestController
public class StreamController {

    private final RedisSubscriber redisSubscriber;

    public StreamController(RedisSubscriber redisSubscriber) {
        this.redisSubscriber = redisSubscriber;
    }

    @GetMapping(value = "/api/stream/ping", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> ping() {
        return Flux.interval(Duration.ofSeconds(5))
                .map(i -> ServerSentEvent.<String>builder("heartbeat")
                        .event("heartbeat")
                        .id(Long.toString(i))
                        .build());
    }
}
