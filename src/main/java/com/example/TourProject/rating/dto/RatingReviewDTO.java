package com.example.TourProject.rating.dto;

import java.time.Instant;

public record RatingReviewDTO(
        Long id,
        Long userId,
        Integer stars,
        String comment,
        Instant updatedAt
) {}
