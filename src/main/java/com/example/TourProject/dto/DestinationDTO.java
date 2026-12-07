package com.example.TourProject.dto; // adjust to your actual DTO package

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record DestinationDTO(
        Long id,

        @NotBlank(message = "Name of destination cannot be blank")
        @Size(max = 120, message = "Name cannot exceed 120 characters")
        String name,

        @NotBlank(message = "State of destination cannot be blank")
        @Size(max = 120, message = "State cannot exceed 120 characters")
        String state,

        @Size(max = 255, message = "Nearby cities cannot exceed 255 characters")
        String nearbyCities,

        @Positive(message = "Distance must be positive")
        BigDecimal distanceFromAddis,

        @Size(max = 60, message = "Average temperature cannot exceed 60 characters")
        String averageTemp,

        @Positive(message = "Cost must be positive")
        BigDecimal estimatedCost,

        @Size(max = 80, message = "Category cannot exceed 80 characters")
        String category,

        String description
) {}