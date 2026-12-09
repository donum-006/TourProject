package com.example.TourProject.tour_planner.service;

import com.example.TourProject.dmo.Destination;
import com.example.TourProject.dto.DestinationDTO;
import com.example.TourProject.exceptions.DestinationNotFoundException;
import com.example.TourProject.mapper.APIMapper;
import com.example.TourProject.repository.DestinationRepository;
import com.example.TourProject.security.dmo.Users;
import com.example.TourProject.security.repository.UserRepository;
import com.example.TourProject.tour_planner.dmo.SavedTour;
import com.example.TourProject.tour_planner.dto.SavedTourRequest;
import com.example.TourProject.tour_planner.dto.SavedTourResponse;
import com.example.TourProject.tour_planner.repository.SavedTourRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class SavedTourService {
    private final SavedTourRepository savedTourRepository;
    private final UserRepository userRepository;
    private final DestinationRepository destinationRepository;

    public SavedTourService(SavedTourRepository savedTourRepository,
                            UserRepository userRepository,
                            DestinationRepository destinationRepository) {
        this.savedTourRepository = savedTourRepository;
        this.userRepository = userRepository;
        this.destinationRepository = destinationRepository;
    }
    // save tour
    @Transactional
    public SavedTourResponse saveTour(String username, SavedTourRequest request) {
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED,"User not found"));
        Destination destination = destinationRepository.findById(request.destinationID())
                .orElseThrow(() -> new DestinationNotFoundException(request.destinationID()));
        if (savedTourRepository.existsByUser_IdAndDestination_Id(user.getId(),destination.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Destination is already in your saved tours");
        }
        SavedTour savedTour = new SavedTour();
        savedTour.setUser(user);
        savedTour.setDestination(destination);
        savedTour.setPlannedDate(request.plannedDate());
        savedTour.setNotes(request.notes());
        SavedTour persisted = savedTourRepository.save(savedTour);
        return toResponse(persisted);
    }
    // get my tours
    public List<SavedTourResponse> getMyTours(String username) {
        return savedTourRepository.findAllByUser_UsernameOrderByCreatedAtDesc(username)
                .stream()
                .map(this::toResponse)
                .toList();
    }
    // to delete the tour from my saved tour
    @Transactional
    public void deleteMyTour(String username,Long tourId) {
        SavedTour savedTour = savedTourRepository.findByIdAndUser_Username(tourId,username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Saved tour not found with id: " + tourId));
        savedTourRepository.delete(savedTour);
    }

    // for searching inside the saved tours
    public List<SavedTourResponse> searchMySavedTours(
            String username,
            String query,
            String category,
            String state
    ) {
        String normalizedQuery = normalize(query);
        String normalizedCategory = normalize(category);
        String normalizedState = normalize(state);

        return savedTourRepository
                .searchSavedTours(username, normalizedQuery, normalizedCategory, normalizedState)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private String normalize(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }


    // helper method
    private SavedTourResponse toResponse(SavedTour tour) {
        Destination savedDestination = tour.getDestination();
        DestinationDTO savedDestinationDTO = APIMapper.INSTANCE.entityToDTO(savedDestination);
        return new SavedTourResponse(
                tour.getId(),
                tour.getPlannedDate(),
                tour.getNotes(),
                tour.getCreatedAt(),
                savedDestinationDTO
        );
    }
}
