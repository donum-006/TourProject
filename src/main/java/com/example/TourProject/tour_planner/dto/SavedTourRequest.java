package com.example.TourProject.tour_planner.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record SavedTourRequest(
        @NotNull(message = "Destination ID is required")
        Long destinationID,

        @FutureOrPresent(message = "Planned date cannot be in the past")
        LocalDate plannedDate,

        @Size(max = 500, message = "Notes cannot exceed 500 characters")
        String notes
) {}
