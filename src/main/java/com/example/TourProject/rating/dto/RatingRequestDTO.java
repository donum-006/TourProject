package com.example.TourProject.rating.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RatingRequestDTO(
        @NotNull(message = "Stars rating is required")
        @Min(value = 1, message = "Rating must be at least 1 star")
        @Max(value = 5, message = "Rating must be at most 5 stars")
        Integer stars,

        @Size(max = 500, message = "Comment cannot exceed 500 characters")
        String comment
) {}