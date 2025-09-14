package com.easytask.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {
    
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Rotas para User Service
                .route("user-service", r -> r
                        .path("/api/users/**")
                        .filters(f -> f
                                .rewritePath("/api/users/(?<segment>.*)", "/api/users/${segment}")
                                .addRequestHeader("X-Response-Time", System.currentTimeMillis() + "")
                        )
                        .uri("lb://user-service"))
                
                // Rotas para Task Service
                .route("task-service", r -> r
                        .path("/api/tasks/**")
                        .filters(f -> f
                                .rewritePath("/api/tasks/(?<segment>.*)", "/api/tasks/${segment}")
                                .addRequestHeader("X-Response-Time", System.currentTimeMillis() + "")
                        )
                        .uri("lb://task-service"))
                
                // Rotas para Notification Service
                .route("notification-service", r -> r
                        .path("/api/notifications/**")
                        .filters(f -> f
                                .rewritePath("/api/notifications/(?<segment>.*)", "/api/notifications/${segment}")
                                .addRequestHeader("X-Response-Time", System.currentTimeMillis() + "")
                        )
                        .uri("lb://notification-service"))
                
                // Rota para Service Registry (Eureka)
                .route("eureka", r -> r
                        .path("/eureka/**")
                        .uri("http://localhost:8761"))
                
                .build();
    }
}
