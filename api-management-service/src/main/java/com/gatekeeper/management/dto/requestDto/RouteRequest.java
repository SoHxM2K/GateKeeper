package com.gatekeeper.management.dto.requestDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.Set;

public record RouteRequest(
        @NotBlank(message = "Route name is required")
        @Size(max = 100, message = "Route name must be at most 100 characters")
        String name,

        @NotBlank(message = "Source path prefix is required")
        @Pattern(regexp = "^/.*", message = "Source path prefix must start with '/'")
        String sourcePathPrefix,

        @NotBlank(message = "Target base URL is required")
        @Pattern(regexp = "^https?://.*", message = "Target base URL must start with http:// or https://")
        String targetBaseUrl,

        @NotEmpty(message = "At least one HTTP method is required")
        Set<@NotBlank(message = "HTTP method must not be blank") String> allowedMethods,

        boolean authRequired,

        boolean enabled,

        @Min(value = 100, message = "Timeout must be at least 100 ms")
        @Max(value = 60000, message = "Timeout must be at most 60000 ms")
        Integer timeoutMs,

        @Valid
        List<HeaderRuleRequest> headerRules
) {
    public record HeaderRuleRequest(
            @NotBlank(message = "Header action is required")
            String action,

            @NotBlank(message = "Header name is required")
            String headerName,

            String headerValue
    ) {
    }
}