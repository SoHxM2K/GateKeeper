package com.gatekeeper.management.dto.responseDto;

import com.gatekeeper.management.entity.RouteHeaderRule;

public class HeaderRuleResponse {

    private Long id;
    private String direction;
    private String action;
    private String headerName;
    private String headerValue;

    public HeaderRuleResponse(Long id, String direction, String action, String headerName, String headerValue) {
        this.id = id;
        this.direction = direction;
        this.action = action;
        this.headerName = headerName;
        this.headerValue = headerValue;
    }

    public static HeaderRuleResponse from(RouteHeaderRule rule) {
        return new HeaderRuleResponse(rule.getId(), rule.getDirection(),
                rule.getAction(), rule.getHeaderName(), rule.getHeaderValue());
    }

    public Long getId() {
        return id;
    }

    public String getDirection() {
        return direction;
    }

    public String getAction() {
        return action;
    }

    public String getHeaderName() {
        return headerName;
    }

    public String getHeaderValue() {
        return headerValue;
    }
}
