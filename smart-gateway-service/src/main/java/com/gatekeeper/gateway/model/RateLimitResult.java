package com.gatekeeper.gateway.model;

public class RateLimitResult {

    private boolean allowed;
    private long limit;
    private long remaining;
    private long retryAfterSeconds;

    public RateLimitResult(boolean allowed, long limit, long remaining, long retryAfterSeconds) {
        this.allowed = allowed;
        this.limit = limit;
        this.remaining = remaining;
        this.retryAfterSeconds = retryAfterSeconds;
    }

    public static RateLimitResult skipped() {
        return new RateLimitResult(true, 0, 0, 0);
    }

    public boolean isAllowed() {
        return allowed;
    }

    public long getLimit() {
        return limit;
    }

    public long getRemaining() {
        return remaining;
    }

    public long getRetryAfterSeconds() {
        return retryAfterSeconds;
    }
}
