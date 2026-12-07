package com.example.TourProject.service;

import com.example.TourProject.dmo.Destination;
import com.example.TourProject.dto.DestinationDTO;
import com.example.TourProject.exceptions.DestinationNotFoundException;
import com.example.TourProject.mapper.APIMapper;
import com.example.TourProject.repository.DestinationRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DestinationService {
    private final DestinationRepository destinationRepository;

    public DestinationService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }
    // search by id
    public DestinationDTO findById(Long id) {
       Destination destination = destinationRepository.findById(id)
               .orElseThrow(() -> new DestinationNotFoundException(id));
       return APIMapper.INSTANCE.entityToDTO(destination);
    }
    // search by category or state
    public List<DestinationDTO> findDestinationsByCategoryOrState(
            String category,
            String state) {
        List<Destination> destinations = destinationRepository.findByCategoryOrState(category,state);
        List<DestinationDTO> result = new ArrayList<>();
        if (destinations != null) {
            for (Destination d : destinations) {
                result.add(APIMapper.INSTANCE.entityToDTO(d));
            }
        }
        return result;
    }

    // for saving the destination
    public DestinationDTO saveDestination(DestinationDTO destinationDTO) {
        Destination incomingDestination = APIMapper.INSTANCE.DTOToEntity(destinationDTO);
        Destination storedDestination = destinationRepository.save(incomingDestination);
        return APIMapper.INSTANCE.entityToDTO(storedDestination);

    }
    // for updating destination
    public DestinationDTO updateDestination(Long id,DestinationDTO dto) {
        Destination destinationToBeUpdated = destinationRepository.findById(id)
                .orElseThrow(() -> new DestinationNotFoundException(id));
        APIMapper.INSTANCE.updateDestinationEntityFromDestinationDTO(dto,destinationToBeUpdated);
        Destination savedUpdate = destinationRepository.save(destinationToBeUpdated);
        return APIMapper.INSTANCE.entityToDTO(savedUpdate);

    }

    // for deleting destination

    public void deleteDestination(Long id) {
        Destination destinationToBeDeleted  = destinationRepository.findById(id)
                .orElseThrow(() ->new DestinationNotFoundException(id));
        destinationRepository.delete(destinationToBeDeleted);
    }



}

