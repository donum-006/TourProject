package com.example.TourProject.tour_planner.dto;

import com.example.TourProject.dto.DestinationDTO;

import java.time.Instant;
import java.time.LocalDate;

public record SavedTourResponse(
        Long id,
        LocalDate plannedDate,
        String notes,
        Instant createdAt,
        DestinationDTO destination
) {}
