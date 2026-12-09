package com.example.TourProject.controllers;

import com.example.TourProject.dto.DestinationDTO;
import com.example.TourProject.service.DestinationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/destination")
public class DestinationController {

    private final DestinationService destinationService;

    public DestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }
    // search by id
    @GetMapping("/search/{id}")
    public ResponseEntity<DestinationDTO> findById(@PathVariable Long id) {
        DestinationDTO destinationDTO = destinationService.findById(id);
        return ResponseEntity.ok(destinationDTO);
    }

    // for searching the destination by category, and/or state or listing all destinations
    @GetMapping("/")
    public ResponseEntity<List<DestinationDTO>> findDestinations(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String state) {
        List<DestinationDTO> destinationDTOList = destinationService
                .findDestinationsByCategoryOrState(category,state);
        return ResponseEntity.ok(destinationDTOList);

    }

    // for saving the destinations
    @PostMapping("/save")
    public ResponseEntity<DestinationDTO> saveDestination(
            @Valid @RequestBody DestinationDTO destinationDTO) {
        DestinationDTO savedDestination = destinationService.saveDestination(destinationDTO);
        return ResponseEntity.ok().body(savedDestination);

    }
    // for updating destinations

    @PutMapping("/update/{id}")
    public ResponseEntity<DestinationDTO> updateDestination (@PathVariable Long id,
                                                             @Valid @RequestBody DestinationDTO destinationDTO) {
        DestinationDTO updatedResult = destinationService.updateDestination(id, destinationDTO);
        return ResponseEntity.ok().body(updatedResult);

    }
    // for deleting
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
        return ResponseEntity.ok().build();
    }





}
