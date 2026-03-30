package com.lms.api.controller;

import com.lms.api.client.DataServiceClient;
import com.lms.api.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')")
public class AdminController {

	@Autowired
    private  DataServiceClient dataServiceClient;
	@Autowired
    private  PasswordEncoder   passwordEncoder;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<AdminDashboardDto>> dashboard() {
        Map<String, Long> stats = dataServiceClient.getStats();
        AdminDashboardDto dto = new AdminDashboardDto(
        	    stats.getOrDefault("users", 0L),
        	    stats.getOrDefault("courses", 0L),
        	    stats.getOrDefault("offerings", 0L)
        	);
        return ResponseEntity.ok(ApiResponse.ok(dto));
    }

    // ── Users ─────────────────────────────────────────────────────────────────

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<UserDto>>> getAllUsers() {
        return ResponseEntity.ok(ApiResponse.ok(dataServiceClient.getAllUsers()));
    }

    @PostMapping("/users")
    public ResponseEntity<ApiResponse<UserDto>> createUser(@Valid @RequestBody CreateUserRequest request) {
        request.setPassword(passwordEncoder.encode(request.getPassword()));
        UserDto created = dataServiceClient.createUser(request);
        return ResponseEntity.ok(ApiResponse.ok("User created successfully", created));
    }

    // ── Courses ───────────────────────────────────────────────────────────────

    @GetMapping("/courses")
    public ResponseEntity<ApiResponse<List<CourseDto>>> getAllCourses() {
        return ResponseEntity.ok(ApiResponse.ok(dataServiceClient.getAllCourses()));
    }

    @PostMapping("/courses")
    public ResponseEntity<ApiResponse<CourseDto>> createCourse(@Valid @RequestBody CreateCourseRequest request) {
        CourseDto created = dataServiceClient.createCourse(request);
        return ResponseEntity.ok(ApiResponse.ok("Course created successfully", created));
    }

    // ── Offerings ─────────────────────────────────────────────────────────────

    @GetMapping("/offerings")
    public ResponseEntity<ApiResponse<List<OfferingDto>>> getAllOfferings() {
        return ResponseEntity.ok(ApiResponse.ok(dataServiceClient.getAllOfferings()));
    }

    @PostMapping("/offerings")
    public ResponseEntity<ApiResponse<OfferingDto>> createOffering(@Valid @RequestBody CreateOfferingRequest request) {
        OfferingDto created = dataServiceClient.createOffering(request);
        return ResponseEntity.ok(ApiResponse.ok("Offering created successfully", created));
    }

    @DeleteMapping("/offerings/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteOffering(@PathVariable Long id) {
        dataServiceClient.deleteOffering(id);
        return ResponseEntity.ok(ApiResponse.ok("Offering deleted", null));
    }
}
