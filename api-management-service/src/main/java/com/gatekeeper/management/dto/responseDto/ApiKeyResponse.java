package com.gatekeeper.management.dto.responseDto;

import java.time.Instant;

public record ApiKeyResponse(
        Long id,
        Long organizationId,
        String name,
        String keyPrefix,
        String rawKey,
        boolean active,
        Long rateLimitPolicyId,
        Instant expiresAt,
        Instant createdAt
) {
}