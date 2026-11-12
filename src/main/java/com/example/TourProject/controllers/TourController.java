package com.example.TourProject.controllers;

import com.example.TourProject.dmo.Destination;
import com.example.TourProject.service.DestinationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TourController {

    private final DestinationService destinationService;

    public TourController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }
    // search for places to make tour or list all if no parameter is given.
    // possible to search by name,state,category
    @GetMapping("/api/search")
    public Iterable<Destination> searchOrListAllPlaces(@RequestParam(required = false) String name,
                                                       @RequestParam(required = false) String state,
                                                       @RequestParam(required = false) String category) {
        if (name != null && !name.isEmpty()) {
            return destinationService.findByName(name);
        } else if (state != null && !state.isEmpty()) {
            return destinationService.findByState(state);
        } else if (category != null && !category.isEmpty()) {
            return destinationService.findByCategory(category);
        } else {
            return destinationService.findAllDestinations();
        }
    }
    @GetMapping("/api/searchs/{id}")
    public Destination findById(@PathVariable Long id) {
        return destinationService.findById(id);
    }


}
