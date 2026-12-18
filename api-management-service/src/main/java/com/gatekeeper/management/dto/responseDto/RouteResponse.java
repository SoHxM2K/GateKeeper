package com.gatekeeper.management.dto.responseDto;

import java.time.Instant;
import java.util.List;
import java.util.Set;

public record RouteResponse(
        Long id,
        Long organizationId,
        String name,
        String sourcePathPrefix,
        String targetBaseUrl,
        Set<String> allowedMethods,
        boolean authRequired,
        boolean enabled,
        Integer timeoutMs,
        List<HeaderRuleResponse> headerRules,
        Instant createdAt,
        Instant updatedAt
) {
    public record HeaderRuleResponse(
            String action,
            String headerName,
            String headerValue
    ) {
    }
}