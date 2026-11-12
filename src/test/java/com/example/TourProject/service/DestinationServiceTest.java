package com.example.TourProject.service;

import com.example.TourProject.dmo.Destination;
import com.example.TourProject.repository.DestinationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DestinationServiceTest {
    @Mock
    private DestinationRepository destinationRepository;
    @InjectMocks
    private DestinationService destinationService;

    @Test
    void shouldReturnDestinationWhenIdExists(){
        //arrange data
        Long targetID = 1L;
        Destination mockDestination = new Destination();
        mockDestination.setId(targetID);
        mockDestination.setName("Lalibala");

        when(destinationRepository.findById(targetID)).thenReturn(Optional.of(mockDestination));
        Destination result = destinationService.findById(targetID);
        assertNotNull(result);
        assertEquals("Lalibala",result.getName());
        verify(destinationRepository,times(1)).findById(targetID);
    }
}
