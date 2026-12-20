package com.gatekeeper.gateway.model;

import com.gatekeeper.gateway.dto.GatewayRoute;
import org.springframework.web.util.pattern.PathPattern;

public class CompiledRoute {

    private GatewayRoute gatewayRoute;
    private PathPattern pathPattern;
    private String sourcePathPrefix;

    public CompiledRoute(GatewayRoute gatewayRoute, PathPattern pathPattern, String sourcePathPrefix) {
        this.gatewayRoute = gatewayRoute;
        this.pathPattern = pathPattern;
        this.sourcePathPrefix = sourcePathPrefix;
    }

    public GatewayRoute getGatewayRoute() {
        return gatewayRoute;
    }

    public PathPattern getPathPattern() {
        return pathPattern;
    }

    public String getSourcePathPrefix() {
        return sourcePathPrefix;
    }
}
