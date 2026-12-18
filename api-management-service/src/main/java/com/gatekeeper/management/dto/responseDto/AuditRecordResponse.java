package com.gatekeeper.management.dto.responseDto;

import com.gatekeeper.management.entity.ControlPlaneAuditRecord;

import java.time.LocalDateTime;

public class AuditRecordResponse {

    private Long id;
    private String actor;
    private String action;
    private String resourceType;
    private String resourceId;
    private String correlationId;
    private Long durationMs;
    private String result;
    private String details;
    private LocalDateTime createdAt;

    public AuditRecordResponse(Long id, String actor, String action, String resourceType,
                               String resourceId, String correlationId, Long durationMs,
                               String result, String details, LocalDateTime createdAt) {
        this.id = id;
        this.actor = actor;
        this.action = action;
        this.resourceType = resourceType;
        this.resourceId = resourceId;
        this.correlationId = correlationId;
        this.durationMs = durationMs;
        this.result = result;
        this.details = details;
        this.createdAt = createdAt;
    }

    public static AuditRecordResponse from(ControlPlaneAuditRecord record) {
        return new AuditRecordResponse(record.getId(), record.getActor(), record.getAction(),
                record.getResourceType(), record.getResourceId(), record.getCorrelationId(),
                record.getDurationMs(), record.getResult(), record.getDetails(), record.getCreatedAt());
    }

    public Long getId() {
        return id;
    }

    public String getActor() {
        return actor;
    }

    public String getAction() {
        return action;
    }

    public String getResourceType() {
        return resourceType;
    }

    public String getResourceId() {
        return resourceId;
    }

    public String getCorrelationId() {
        return correlationId;
    }

    public Long getDurationMs() {
        return durationMs;
    }

    public String getResult() {
        return result;
    }

    public String getDetails() {
        return details;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
