package com.example.TourProject.service;

import com.example.TourProject.dmo.Destination;
import com.example.TourProject.repository.DestinationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DestinationService {
    private final DestinationRepository destinationRepository;

    public DestinationService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }
    public Iterable<Destination> findAllDestinations() {
        return destinationRepository.findAll();
    }
    public List<Destination> findByCategory(String category) {
        return destinationRepository.findByCategory(category);
    }
    public List<Destination> findByName(String name) {
        return destinationRepository.findByName(name);
    }
    public List<Destination> findByState(String state) {return destinationRepository.findByState(state);}

    public Destination findById(Long id) {
        return destinationRepository.findById(id).get();
    }
}
