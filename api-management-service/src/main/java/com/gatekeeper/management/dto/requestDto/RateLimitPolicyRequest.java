package com.gatekeeper.management.dto.requestDto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RateLimitPolicyRequest(
        @NotBlank(message = "Policy name is required")
        @Size(max = 100, message = "Policy name must be at most 100 characters")
        String name,

        @NotNull(message = "Requests per window is required")
        @Min(value = 1, message = "Requests per window must be at least 1")
        Integer requestsPerWindow,

        @NotNull(message = "Window duration is required")
        @Min(value = 1, message = "Window must be at least 1 second")
        @Max(value = 86400, message = "Window must be at most 86400 seconds")
        Integer windowSeconds,

        @Min(value = 1, message = "Burst capacity must be at least 1")
        Integer burstCapacity,

        boolean enabled
) {
}