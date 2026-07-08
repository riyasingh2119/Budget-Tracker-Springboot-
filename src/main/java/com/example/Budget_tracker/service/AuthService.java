package com.example.Budget_tracker.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Budget_tracker.dto.LoginRequest;
import com.example.Budget_tracker.dto.RegisterRequest;
import com.example.Budget_tracker.entities.User;
import com.example.Budget_tracker.repository.UserRepository;
import com.example.Budget_tracker.security.JwtUtil;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public String registerUser(RegisterRequest request) {
        // 1. Check if user already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email is already registered!");
        }

        // 2. Create new user and encrypt password
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // Encrypting!
        user.setRole(request.getRole());

        // 3. Save to database
        userRepository.save(user);

        return "User registered successfully!";
    }

    public String loginUser(LoginRequest request) {
        // 1. Find user by email
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            // 2. Check if passwords match
            if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                // 3. Passwords match! Generate and return the JWT token
                return jwtUtil.generateToken(user.getEmail(), user.getRole().name());
            }
        }
        throw new RuntimeException("Invalid email or password!");
    }
}