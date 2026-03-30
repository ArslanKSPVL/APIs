package com.lms.api.controller;

import com.lms.api.client.DataServiceClient;
import com.lms.api.dto.ApiResponse;
import com.lms.api.dto.AuthResponse;
import com.lms.api.dto.LoginRequest;
import com.lms.api.dto.UserDto;
import com.lms.api.security.JwtUtil;
import com.lms.api.service.AuthService;

import lombok.RequiredArgsConstructor;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    @Autowired
    private  DataServiceClient dataServiceClient;
    @Autowired
    private  JwtUtil           jwtUtil;
    @Autowired
    private  PasswordEncoder   passwordEncoder;
    @Autowired
    private AuthService service;
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest request) {
        try {
            // Send username + raw password to data-service for BCrypt verification
            // data-service returns UserDto (without password) if credentials are valid,
            // or throws FeignException with 401 if invalid
            UserDto user = dataServiceClient.verifyCredentials(
                    Map.of("username", request.getUsername(),
                           "password", request.getPassword())
            );

            String token = jwtUtil.generateToken(user.getUsername(), user.getRoles());

            AuthResponse authResponse = new AuthResponse(
                    token,
                    user.getUsername(),
                    user.getFullName(),
                    user.getRoles()
            );

            return ResponseEntity.ok(ApiResponse.ok("Login successful", authResponse));

        } catch (Exception e) {
            System.err.println("[AuthController] Login failed: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.error("Invalid username or password"));
        }
    }
}
