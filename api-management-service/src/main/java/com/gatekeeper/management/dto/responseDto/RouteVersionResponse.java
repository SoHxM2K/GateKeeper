package com.gatekeeper.management.dto.responseDto;

import com.gatekeeper.management.entity.RouteConfigurationVersion;

import java.time.LocalDateTime;

public class RouteVersionResponse {

    private Long id;
    private String routeId;
    private Long versionNumber;
    private String changeType;
    private String configurationSnapshot;
    private LocalDateTime createdAt;

    public RouteVersionResponse(Long id, String routeId, Long versionNumber, String changeType,
                                String configurationSnapshot, LocalDateTime createdAt) {
        this.id = id;
        this.routeId = routeId;
        this.versionNumber = versionNumber;
        this.changeType = changeType;
        this.configurationSnapshot = configurationSnapshot;
        this.createdAt = createdAt;
    }

    public static RouteVersionResponse from(RouteConfigurationVersion version) {
        return new RouteVersionResponse(version.getId(), version.getRouteId(), version.getVersionNumber(),
                version.getChangeType(), version.getConfigurationSnapshot(), version.getCreatedAt());
    }

    public Long getId() {
        return id;
    }

    public String getRouteId() {
        return routeId;
    }

    public Long getVersionNumber() {
        return versionNumber;
    }

    public String getChangeType() {
        return changeType;
    }

    public String getConfigurationSnapshot() {
        return configurationSnapshot;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
