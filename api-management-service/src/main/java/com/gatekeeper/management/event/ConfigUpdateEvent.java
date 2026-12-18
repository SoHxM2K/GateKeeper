package com.gatekeeper.management.event;

import java.time.Instant;

public record ConfigUpdateEvent(
        String eventType,
        String entityType,
        String entityId,
        Instant timestamp
) {
    public static ConfigUpdateEvent of(String eventType, String entityType, Object entityId) {
        return new ConfigUpdateEvent(
                eventType,
                entityType,
                String.valueOf(entityId),
                Instant.now()
        );
    }
}