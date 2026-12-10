package com.example.TourProject.rating.controller;

import com.example.TourProject.rating.dto.RatingRequestDTO;
import com.example.TourProject.rating.dto.RatingSummaryDTO;
import com.example.TourProject.rating.service.DestinationRatingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/destinations/{destinationId}/ratings")
public class DestinationRatingController {

    private final DestinationRatingService service;

    public DestinationRatingController(DestinationRatingService service) {
        this.service = service;
    }

    @GetMapping
    public RatingSummaryDTO getRatings(
            @PathVariable Long destinationId,
            @RequestHeader(value = "X-User-Id", required = false) Long userId
    ) {
        return service.getSummary(destinationId, userId);
    }

    @PostMapping
    public ResponseEntity<?> saveRating(
            @PathVariable Long destinationId,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @Valid @RequestBody RatingRequestDTO request
    ) {
        try {
            return ResponseEntity.ok(service.upsertRating(destinationId, userId, request));
        } catch (IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", ex.getMessage()));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }
}