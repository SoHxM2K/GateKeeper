package com.gatekeeper.management.event;

import java.time.LocalDateTime;

public class GatewayConfigurationChangeEvent {

    private final String eventId;
    private final String eventType;
    private final String changeType;
    private final Long organizationId;
    private final String routeId;
    private final Long configurationVersion;
    private final LocalDateTime occurredAt;

    public GatewayConfigurationChangeEvent(String eventId, String eventType, String changeType,
                                           Long organizationId, String routeId,
                                           Long configurationVersion, LocalDateTime occurredAt) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.changeType = changeType;
        this.organizationId = organizationId;
        this.routeId = routeId;
        this.configurationVersion = configurationVersion;
        this.occurredAt = occurredAt;
    }

    public String getEventId() {
        return eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public String getChangeType() {
        return changeType;
    }

    public Long getOrganizationId() {
        return organizationId;
    }

    public String getRouteId() {
        return routeId;
    }

    public Long getConfigurationVersion() {
        return configurationVersion;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }
}