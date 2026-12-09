package com.example.TourProject.tour_planner.controller;

import com.example.TourProject.tour_planner.dto.SavedTourRequest;
import com.example.TourProject.tour_planner.dto.SavedTourResponse;
import com.example.TourProject.tour_planner.service.SavedTourService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/tours")
public class SavedTourController {
    private final SavedTourService savedTourService;

    public SavedTourController(SavedTourService savedTourService) {
        this.savedTourService = savedTourService;
    }

    // for saving tour to my tour list
    @PostMapping
    public ResponseEntity<SavedTourResponse> saveTours(Principal principal,
                                                       @Valid @RequestBody SavedTourRequest request) {
        SavedTourResponse savedTourResponse = savedTourService.saveTour(principal.getName(),request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTourResponse);
    }

    // for selecting all my saved tours
    @GetMapping
    public ResponseEntity<List<SavedTourResponse>> getMyTours(Principal principal){
        List<SavedTourResponse> toursList = savedTourService.getMyTours(principal.getName());
        return ResponseEntity.ok().body(toursList);
    }

    // for deleting tour
    @DeleteMapping("/{tourId}")
    public ResponseEntity<Void> deleteTour(Principal principal,@PathVariable Long tourId) {
        savedTourService.deleteMyTour(principal.getName(),tourId);
        return ResponseEntity.noContent().build();
    }

    // for searching inside the tour list
    @GetMapping("/search")
    public ResponseEntity<List<SavedTourResponse>> searchMySavedTours(
            Principal principal,
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String state
    ) {
        return ResponseEntity.ok(
                savedTourService.searchMySavedTours(principal.getName(), query, category, state)
        );
    }



}
