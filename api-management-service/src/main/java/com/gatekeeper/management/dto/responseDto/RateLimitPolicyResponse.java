package com.gatekeeper.management.dto.responseDto;

import java.time.Instant;

public record RateLimitPolicyResponse(
        Long id,
        Long organizationId,
        String name,
        Integer requestsPerWindow,
        Integer windowSeconds,
        Integer burstCapacity,
        boolean enabled,
        Instant createdAt,
        Instant updatedAt
) {
}