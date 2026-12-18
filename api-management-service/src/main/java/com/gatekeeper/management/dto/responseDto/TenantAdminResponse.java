package com.gatekeeper.management.dto.responseDto;

import com.gatekeeper.management.entity.ManagementUser;

public class TenantAdminResponse {

    private Long id;
    private Long organizationId;
    private String username;
    private boolean enabled;

    public TenantAdminResponse(Long id, Long organizationId, String username, boolean enabled) {
        this.id = id;
        this.organizationId = organizationId;
        this.username = username;
        this.enabled = enabled;
    }

    public static TenantAdminResponse from(ManagementUser user) {
        return new TenantAdminResponse(user.getId(), user.getOrganization().getId(), user.getUsername(),
                user.isEnabled());
    }

    public Long getId() {
        return id;
    }

    public Long getOrganizationId() {
        return organizationId;
    }

    public String getUsername() {
        return username;
    }

    public boolean isEnabled() {
        return enabled;
    }
}
