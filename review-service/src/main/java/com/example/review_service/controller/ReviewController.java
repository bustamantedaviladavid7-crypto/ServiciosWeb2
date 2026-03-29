package com.example.review_service.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/review")
public class ReviewController {

    @GetMapping("/public/info")
    public Map<String, String> getPublicInfo() {
        Map<String, String> response = new HashMap<>();
        response.put("service", "Review Service");
        response.put("status", "Running");
        response.put("message", "Endpoint público - No requiere token");
        return response;
    }

    @GetMapping("/anime/{animeId}")
    public Map<String, Object> getReviewsByAnime(
            @PathVariable String animeId,
            @AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> response = new HashMap<>();

        List<Map<String, String>> reviews = new ArrayList<>();

        Map<String, String> review1 = new HashMap<>();
        review1.put("id", "1");
        review1.put("animeId", animeId);
        review1.put("rating", "5");
        review1.put("comment", "Excelente anime!");
        review1.put("user", "user1");
        reviews.add(review1);

        Map<String, String> review2 = new HashMap<>();
        review2.put("id", "2");
        review2.put("animeId", animeId);
        review2.put("rating", "4");
        review2.put("comment", "Muy recomendado");
        review2.put("user", "user2");
        reviews.add(review2);

        response.put("animeId", animeId);
        response.put("reviews", reviews);
        response.put("totalReviews", reviews.size());
        response.put("user", jwt.getClaimAsString("preferred_username"));
        response.put("email", jwt.getClaimAsString("email"));
        response.put("service", "Review Service");

        return response;
    }
}