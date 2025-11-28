package com.example.API_Gateway.config;

import com.example.API_Gateway.filter.AuthenticationFilter;
import com.example.API_Gateway.filter.AdminAuthorizationFilter;
import com.example.API_Gateway.filter.AuthenticationFilter.Config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    private final AuthenticationFilter authenticationFilter;
    private final AdminAuthorizationFilter adminAuthorizationFilter;

    public GatewayConfig(AuthenticationFilter authenticationFilter,
                         AdminAuthorizationFilter adminAuthorizationFilter) {
        this.authenticationFilter = authenticationFilter;
        this.adminAuthorizationFilter = adminAuthorizationFilter;
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("gateway-health", r -> r.path("/health")
                        .uri("http://localhost:8080"))

                .route("auth-public", r -> r.path("/api/v1/auth/**")
                        .uri("http://localhost:8081"))

                .route("admin-service", r -> r.path("/api/v1/admin/users/**")
                        .filters(f -> f.filter(authenticationFilter.apply(new Config()))
                                       .filter(adminAuthorizationFilter))
                        .uri("http://localhost:8081"))

                .route("products-service", r -> r.path("/api/v1/products/**")
                        .filters(f -> f.filter(authenticationFilter.apply(new Config())))
                        .uri("http://localhost:8082"))

                .build();
    }
}
