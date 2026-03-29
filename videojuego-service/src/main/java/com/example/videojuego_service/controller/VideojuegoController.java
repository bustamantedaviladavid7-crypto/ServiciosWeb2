package com.example.videojuego_service.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/videojuego")
public class VideojuegoController {

    @GetMapping("/public/info")
    public Map<String, String> getPublicInfo() {
        Map<String, String> response = new HashMap<>();
        response.put("service", "Videojuego Service");
        response.put("status", "Running");
        response.put("message", "Servicio de videojuegos de anime - No requiere token");
        return response;
    }

    @GetMapping("/list")
    public Map<String, Object> getVideojuegos(@AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> response = new HashMap<>();

        List<Map<String, String>> videojuegos = Arrays.asList(
                Map.of("id", "1", "title", "Naruto: Ultimate Ninja Storm", "platform", "PS4, PC, Switch", "year", "2016"),
                Map.of("id", "2", "title", "One Piece: Pirate Warriors 4", "platform", "PS4, PC, Switch", "year", "2020"),
                Map.of("id", "3", "title", "Dragon Ball FighterZ", "platform", "PS4, PC, Switch, Xbox", "year", "2018"),
                Map.of("id", "4", "title", "Demon Slayer: Hinokami Chronicles", "platform", "PS4, PS5, PC", "year", "2021"),
                Map.of("id", "5", "title", "My Hero One's Justice 2", "platform", "PS4, PC, Switch", "year", "2020")
        );

        response.put("videojuegos", videojuegos);
        response.put("total", videojuegos.size());
        response.put("user", jwt.getClaimAsString("preferred_username"));
        response.put("email", jwt.getClaimAsString("email"));
        response.put("service", "Videojuego Service");

        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getVideojuegoById(
            @PathVariable String id,
            @AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("title", "Videojuego de anime " + id);
        response.put("description", "Información detallada del videojuego con ID: " + id);
        response.put("user", jwt.getClaimAsString("preferred_username"));
        response.put("service", "Videojuego Service");
        return response;
    }
}