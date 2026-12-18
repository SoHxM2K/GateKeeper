package com.gatekeeper.management.dto.requestDto;

import com.gatekeeper.management.entity.OrganizationStatus;
import jakarta.validation.constraints.NotNull;

public class OrganizationStatusRequest {

    @NotNull
    private OrganizationStatus status;

    public OrganizationStatus getStatus() {
        return status;
    }

    public void setStatus(OrganizationStatus status) {
        this.status = status;
    }
}