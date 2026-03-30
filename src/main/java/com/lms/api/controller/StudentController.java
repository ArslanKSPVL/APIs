package com.lms.api.controller;

import com.lms.api.client.DataServiceClient;
import com.lms.api.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
@PreAuthorize("hasRole('STUDENT')")
public class StudentController {

    private  DataServiceClient dataServiceClient;

    private UserDto currentStudent(UserDetails principal) {
        return dataServiceClient.getUserByUsername(principal.getUsername());
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<List<EnrollmentDto>>> dashboard(
            @AuthenticationPrincipal UserDetails principal) {
        UserDto student = currentStudent(principal);
        List<EnrollmentDto> enrollments = dataServiceClient.getEnrollmentsByStudent(student.getId());
        return ResponseEntity.ok(ApiResponse.ok(enrollments));
    }

    @GetMapping("/courses")
    public ResponseEntity<ApiResponse<List<EnrollmentDto>>> myCourses(
            @AuthenticationPrincipal UserDetails principal) {
        UserDto student = currentStudent(principal);
        return ResponseEntity.ok(ApiResponse.ok(
                dataServiceClient.getEnrollmentsByStudent(student.getId())));
    }

    @GetMapping("/offerings")
    public ResponseEntity<ApiResponse<List<OfferingDto>>> availableOfferings() {
        return ResponseEntity.ok(ApiResponse.ok(dataServiceClient.getAllOfferings()));
    }

    @PostMapping("/offerings/{offeringId}/enroll")
    public ResponseEntity<ApiResponse<EnrollmentDto>> enroll(
            @PathVariable Long offeringId,
            @AuthenticationPrincipal UserDetails principal) {
        UserDto student = currentStudent(principal);
        EnrollmentDto dto = dataServiceClient.enroll(offeringId, student.getId());
        return ResponseEntity.ok(ApiResponse.ok("Enrolled successfully", dto));
    }

    @GetMapping("/attendance")
    public ResponseEntity<ApiResponse<List<AttendanceSessionDto>>> attendance(
            @AuthenticationPrincipal UserDetails principal) {
        UserDto student = currentStudent(principal);
        return ResponseEntity.ok(ApiResponse.ok(
                dataServiceClient.getStudentAttendance(student.getId())));
    }

    @GetMapping("/marks")
    public ResponseEntity<ApiResponse<List<MarksEntryDto>>> marks(
            @AuthenticationPrincipal UserDetails principal) {
        UserDto student = currentStudent(principal);
        return ResponseEntity.ok(ApiResponse.ok(
                dataServiceClient.getStudentMarks(student.getId())));
    }

    @GetMapping("/exams")
    public ResponseEntity<ApiResponse<List<TimetableDto>>> exams() {
        return ResponseEntity.ok(ApiResponse.ok(dataServiceClient.getAllTimetables()));
    }

    @GetMapping("/results")
    public ResponseEntity<ApiResponse<List<ResultDto>>> results(
            @AuthenticationPrincipal UserDetails principal) {
        UserDto student = currentStudent(principal);
        return ResponseEntity.ok(ApiResponse.ok(
                dataServiceClient.getResultsByStudent(student.getId())));
    }
}
