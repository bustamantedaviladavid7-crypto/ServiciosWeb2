package com.example.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("anime-service", r -> r
                        .path("/api/anime/**")
                        .uri("http://localhost:8083"))
                .route("review-service", r -> r
                        .path("/api/review/**")
                        .uri("http://localhost:8084"))
                .route("videojuego-service", r -> r
                        .path("/api/videojuego/**")
                        .uri("http://localhost:8085"))
                .build();
    }
}