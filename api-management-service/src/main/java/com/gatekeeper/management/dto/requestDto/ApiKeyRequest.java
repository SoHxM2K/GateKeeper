package com.gatekeeper.management.dto.requestDto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record ApiKeyRequest(
        @NotBlank(message = "API key name is required")
        @Size(max = 100, message = "API key name must be at most 100 characters")
        String name,

        @Future(message = "Expiration time must be in the future")
        Instant expiresAt,

        Long rateLimitPolicyId
) {
}