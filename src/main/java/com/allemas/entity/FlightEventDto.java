package com.allemas.entity;

import com.fasterxml.jackson.databind.JsonNode;

import java.time.Instant;

public record FlightEventDto(
        String eventType,
        Instant timestamp,
        JsonNode payload
) {}