package com.lms.api.controller;

import com.lms.api.client.DataServiceClient;
import com.lms.api.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculty")
@RequiredArgsConstructor
@PreAuthorize("hasRole('FACULTY')")
public class FacultyController {

    private  DataServiceClient dataServiceClient;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<List<OfferingDto>>> dashboard(
            @AuthenticationPrincipal UserDetails principal) {
        UserDto faculty = dataServiceClient.getUserByUsername(principal.getUsername());
        List<OfferingDto> offerings = dataServiceClient.getOfferingsByFaculty(faculty.getId());
        return ResponseEntity.ok(ApiResponse.ok(offerings));
    }

    @GetMapping("/offering/{id}")
    public ResponseEntity<ApiResponse<OfferingDetailDto>> offeringDetail(@PathVariable Long id) {
    	OfferingDetailDto detail = new OfferingDetailDto(
    	        dataServiceClient.getOfferingById(id),
    	        dataServiceClient.getContents(id),
    	        dataServiceClient.getAnnouncements(id),
    	        dataServiceClient.getAssignments(id),
    	        dataServiceClient.getEnrollmentsByOffering(id),
    	        dataServiceClient.getAttendanceSessions(id),
    	        dataServiceClient.getComponents(id)
    	    );
        return ResponseEntity.ok(ApiResponse.ok(detail));
    }

    @PostMapping("/offering/{id}/content")
    public ResponseEntity<ApiResponse<ContentDto>> addContent(
            @PathVariable Long id,
            @Valid @RequestBody CreateContentRequest request) {
        ContentDto content = dataServiceClient.createContent(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Content added", content));
    }

    @DeleteMapping("/content/{contentId}")
    public ResponseEntity<ApiResponse<Void>> deleteContent(@PathVariable Long contentId) {
        dataServiceClient.deleteContent(contentId);
        return ResponseEntity.ok(ApiResponse.ok("Content deleted", null));
    }

    @PostMapping("/offering/{id}/announcement")
    public ResponseEntity<ApiResponse<AnnouncementDto>> postAnnouncement(
            @PathVariable Long id,
            @Valid @RequestBody CreateAnnouncementRequest request) {
        AnnouncementDto dto = dataServiceClient.createAnnouncement(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Announcement posted", dto));
    }

    @PostMapping("/offering/{id}/assignment")
    public ResponseEntity<ApiResponse<AssignmentDto>> createAssignment(
            @PathVariable Long id,
            @Valid @RequestBody CreateAssignmentRequest request) {
        AssignmentDto dto = dataServiceClient.createAssignment(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Assignment created", dto));
    }

    @PostMapping("/offering/{id}/attendance")
    public ResponseEntity<ApiResponse<AttendanceSessionDto>> saveAttendance(
            @PathVariable Long id,
            @RequestBody SaveAttendanceRequest request) {
        AttendanceSessionDto dto = dataServiceClient.saveAttendance(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Attendance saved", dto));
    }

    @PostMapping("/offering/{id}/assessment-component")
    public ResponseEntity<ApiResponse<AssessmentComponentDto>> addComponent(
            @PathVariable Long id,
            @Valid @RequestBody CreateComponentRequest request) {
        AssessmentComponentDto dto = dataServiceClient.createComponent(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Component added", dto));
    }

    @PostMapping("/offering/{id}/marks")
    public ResponseEntity<ApiResponse<List<MarksEntryDto>>> saveMarks(
            @PathVariable Long id,
            @RequestBody SaveMarksRequest request) {
        List<MarksEntryDto> result = dataServiceClient.saveMarks(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Marks saved", result));
    }
}
