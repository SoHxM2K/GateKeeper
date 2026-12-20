package com.gatekeeper.gateway.exception;

import org.springframework.http.HttpStatus;

public class GatewayPolicyException extends RuntimeException {

    private final HttpStatus status;
    private final String outcome;

    public GatewayPolicyException(HttpStatus status, String message, String outcome) {
        super(message);
        this.status = status;
        this.outcome = outcome;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getOutcome() {
        return outcome;
    }
}
