package com.example.TourProject.security.controller;

import com.example.TourProject.security.dto.RegisterRequest;
import com.example.TourProject.security.dto.UserResponse;
import com.example.TourProject.security.service.UserRegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/auth")
public class UserRegisterController {
    private final UserRegistrationService userRegistrationService;
    private final String roleUser = "ROLE_USER";
    private final String roleAdmin = "ROLE_ADMIN";

    public UserRegisterController(UserRegistrationService userRegistrationService) {
        this.userRegistrationService = userRegistrationService;
    }

     // for user role to sign up
    @PostMapping("/signup")
    public ResponseEntity<UserResponse> signUpRoleUser(@Valid @RequestBody RegisterRequest request) {
        UserResponse created = userRegistrationService.registerUser(request,roleUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/signup/admin")
    public ResponseEntity<UserResponse> signupAdmin(@Valid @RequestBody RegisterRequest request) {
        UserResponse created = userRegistrationService.registerUser(request,roleAdmin);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

}
