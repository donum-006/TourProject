package com.example.TourProject.exceptions;

public class DestinationNotFoundException extends RuntimeException {
    public DestinationNotFoundException(Long id) {
        super("Destination not found with id: " + id);
    }
}
