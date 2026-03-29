package com.example.animeservice.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/anime")
public class AnimeController {

    @GetMapping("/public/info")
    public Map<String, String> getPublicInfo() {
        Map<String, String> response = new HashMap<>();
        response.put("service", "Anime Service");
        response.put("status", "Running");
        response.put("version", "1.0.0");
        response.put("message", "Este es un endpoint público - No requiere token");
        return response;
    }

    @GetMapping("/list")
    public Map<String, Object> getAnimeList(@AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> response = new HashMap<>();

        List<Map<String, String>> animes = Arrays.asList(
                Map.of("id", "1", "title", "Naruto", "genre", "Action"),
                Map.of("id", "2", "title", "One Piece", "genre", "Adventure"),
                Map.of("id", "3", "title", "Attack on Titan", "genre", "Dark Fantasy"),
                Map.of("id", "4", "title", "Demon Slayer", "genre", "Action")
        );

        response.put("animes", animes);
        response.put("total", animes.size());
        response.put("user", jwt.getClaimAsString("preferred_username"));
        response.put("email", jwt.getClaimAsString("email"));
        response.put("service", "Anime Service");

        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getAnimeById(
            @PathVariable String id,
            @AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("title", "Anime " + id);
        response.put("description", "Descripción del anime con ID: " + id);
        response.put("user", jwt.getClaimAsString("preferred_username"));
        response.put("service", "Anime Service");
        return response;
    }
}
