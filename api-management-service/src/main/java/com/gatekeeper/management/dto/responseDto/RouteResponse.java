package com.gatekeeper.management.dto.responseDto;

import com.gatekeeper.management.entity.ApiRoute;
import com.gatekeeper.management.entity.RouteHeaderRule;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class RouteResponse {

    private Long id;
    private Long organizationId;
    private String routeId;
    private String name;
    private String pathPattern;
    private String targetBaseUrl;
    private String targetPathPrefix;
    private Integer requestsPerMinute;
    private Integer responseTimeoutMs;
    private boolean idempotencyEnabled;
    private boolean active;
    private Long configurationVersion;
    private Set<String> allowedMethods;
    private List<HeaderRuleResponse> headerRules;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public RouteResponse(Long id, Long organizationId, String routeId, String name, String pathPattern,
                         String targetBaseUrl, String targetPathPrefix, Integer requestsPerMinute,
                         Integer responseTimeoutMs, boolean idempotencyEnabled, boolean active,
                         Long configurationVersion, Set<String> allowedMethods,
                         List<HeaderRuleResponse> headerRules, LocalDateTime createdAt,
                         LocalDateTime updatedAt) {
        this.id = id;
        this.organizationId = organizationId;
        this.routeId = routeId;
        this.name = name;
        this.pathPattern = pathPattern;
        this.targetBaseUrl = targetBaseUrl;
        this.targetPathPrefix = targetPathPrefix;
        this.requestsPerMinute = requestsPerMinute;
        this.responseTimeoutMs = responseTimeoutMs;
        this.idempotencyEnabled = idempotencyEnabled;
        this.active = active;
        this.configurationVersion = configurationVersion;
        this.allowedMethods = allowedMethods;
        this.headerRules = headerRules;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static RouteResponse from(ApiRoute route) {
        List<HeaderRuleResponse> rules = new ArrayList<HeaderRuleResponse>();
        for(RouteHeaderRule rule : route.getHeaderRules()) {
            rules.add(HeaderRuleResponse.from(rule));
        }

        return new RouteResponse(route.getId(), route.getOrganization().getId(), route.getRouteId(),
                route.getName(), route.getPathPattern(), route.getTargetBaseUrl(), route.getTargetPathPrefix(),
                route.getRequestsPerMinute(), route.getResponseTimeoutMs(), route.isIdempotencyEnabled(),
                route.isActive(), route.getConfigurationVersion(), route.getAllowedMethods(), rules,
                route.getCreatedAt(), route.getUpdatedAt());
    }

    public Long getId() {
        return id;
    }

    public Long getOrganizationId() {
        return organizationId;
    }

    public String getRouteId() {
        return routeId;
    }

    public String getName() {
        return name;
    }

    public String getPathPattern() {
        return pathPattern;
    }

    public String getTargetBaseUrl() {
        return targetBaseUrl;
    }

    public String getTargetPathPrefix() {
        return targetPathPrefix;
    }

    public Integer getRequestsPerMinute() {
        return requestsPerMinute;
    }

    public Integer getResponseTimeoutMs() {
        return responseTimeoutMs;
    }

    public boolean isIdempotencyEnabled() {
        return idempotencyEnabled;
    }

    public boolean isActive() {
        return active;
    }

    public Long getConfigurationVersion() {
        return configurationVersion;
    }

    public Set<String> getAllowedMethods() {
        return allowedMethods;
    }

    public List<HeaderRuleResponse> getHeaderRules() {
        return headerRules;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
