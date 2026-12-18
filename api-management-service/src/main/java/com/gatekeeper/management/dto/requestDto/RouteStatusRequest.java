package com.gatekeeper.management.dto.requestDto;

import jakarta.validation.constraints.NotNull;

public class RouteStatusRequest {

    @NotNull
    private Boolean active;

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
