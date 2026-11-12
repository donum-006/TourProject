package com.example.TourProject.controller;

import com.example.TourProject.controllers.TourController;
import com.example.TourProject.service.DestinationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TourController.class)
class TourControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DestinationService destinationService;

    @Test
    void shouldCallFindByNameWhenNameParamIsProvided() throws Exception {
        // ARRANGE
        String searchName = "Gheralta Mountain";
        when(destinationService.findByName(searchName)).thenReturn(Collections.emptyList());

        // ACT & ASSERT
        mockMvc.perform(get("/api/search")
                        .param("name", searchName))
                .andExpect(status().isOk());

        verify(destinationService, times(1)).findByName(searchName);
        verify(destinationService, never()).findAllDestinations();
    }
}