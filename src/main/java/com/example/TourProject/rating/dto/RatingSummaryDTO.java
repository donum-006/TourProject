package com.example.TourProject.rating.dto;

import java.util.List;

public record RatingSummaryDTO(
        Long destinationId,
        double averageRating,
        long ratingCount,
        int userRating,
        String userComment,
        List<RatingReviewDTO> reviews
) {}