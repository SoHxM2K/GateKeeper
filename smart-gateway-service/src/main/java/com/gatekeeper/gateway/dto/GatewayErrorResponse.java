package com.gatekeeper.gateway.dto;

import java.time.LocalDateTime;

public class GatewayErrorResponse {

    private int status;
    private String message;
    private String correlationId;
    private LocalDateTime timestamp;

    public GatewayErrorResponse(int status, String message, String correlationId, LocalDateTime timestamp) {
        this.status = status;
        this.message = message;
        this.correlationId = correlationId;
        this.timestamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getCorrelationId() {
        return correlationId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
