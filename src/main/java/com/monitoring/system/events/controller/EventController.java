package com.monitoring.system.events.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.monitoring.system.events.model.EventPayload;
import com.monitoring.system.events.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;
    private final ObjectMapper objectMapper;


    public EventController(EventService eventService, ObjectMapper objectMapper) {
        this.eventService = eventService;
        this.objectMapper = objectMapper;
    }

    @PostMapping
    public ResponseEntity<?> publish(@Valid @RequestBody EventPayload eventPayload) throws Exception {
        eventService.publish(objectMapper.writeValueAsString(eventPayload));
        return ResponseEntity.accepted().build();

    }
}
