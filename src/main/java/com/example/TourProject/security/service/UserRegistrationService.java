package com.example.TourProject.security.service;

import com.example.TourProject.security.dmo.Users;
import com.example.TourProject.security.dto.RegisterRequest;
import com.example.TourProject.security.dto.UserResponse;
import com.example.TourProject.security.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserRegistrationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserRegistrationService(UserRepository userRepository,
                                   PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    // sign new users or admins
    public UserResponse registerUser(RegisterRequest request,String role) {
        String normalizedUsername = request.username().trim().toLowerCase();
        if (userRepository.existsByUsername(normalizedUsername)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Username already exist");
        }
        Users user = new Users();
        user.setUsername(normalizedUsername);
        user.setRole(role);
        user.setPassword(passwordEncoder.encode(request.password()));
        Users saved = userRepository.save(user);
        return new UserResponse(saved.getId(), saved.getUsername(), saved.getRole());
    }
}
