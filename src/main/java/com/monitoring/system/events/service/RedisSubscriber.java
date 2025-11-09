package com.monitoring.system.events.service;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

@Component
public class RedisSubscriber implements MessageListener {

    private final Sinks.Many<String> sink = Sinks.many().multicast().directBestEffort();
    private volatile int clientCount = 0;

    public RedisSubscriber(MeterRegistry registry) {
        Gauge.builder("sse_clients_connected", this, r-> r.clientCount).register(registry);
    }

    public Flux<String> stream() {
        return sink.asFlux();
    }

    public void onClientConnect() {
        clientCount++;
    }

    public void onClientDisconnect() {
        clientCount = Math.max(0, clientCount-1);
    }

    @Override
    public void onMessage(Message message, byte[] pattern) {
        sink.tryEmitNext(new String(message.getBody()));
    }

}
