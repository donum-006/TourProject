package com.example.TourProject.security.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Username cannot be blank")
        @Pattern(regexp = "^\\S+$", message = "Invalid username")
        @Size(min = 4,message = "Username cannot be less than 4 character(s)")
        @Size(max = 120,message = "Username cannot exceed 120 characters")
        String username,

        @NotBlank(message = "Password cannot be blank")
        @Size(min = 6,message = "Password cannot be less than 6 character(s)")
        @Size(max = 72, message = "Password cannot exceed 72 characters")
        String password) {
}
