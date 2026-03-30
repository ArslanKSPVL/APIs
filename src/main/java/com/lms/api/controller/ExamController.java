package com.lms.api.controller;

import com.lms.api.client.DataServiceClient;
import com.lms.api.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exam")
@RequiredArgsConstructor
@PreAuthorize("hasRole('EXAM_CELL')")
public class ExamController {

    private  DataServiceClient dataServiceClient;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<ExamDashboardDto>> dashboard() {
    	ExamDashboardDto dto = new ExamDashboardDto(
    	        dataServiceClient.getAllOfferings(),
    	        dataServiceClient.getAllTimetables(),
    	        dataServiceClient.getAllResults()
    	    );
        return ResponseEntity.ok(ApiResponse.ok(dto));
    }

    @PostMapping("/timetable")
    public ResponseEntity<ApiResponse<TimetableDto>> addTimetable(
            @Valid @RequestBody CreateTimetableRequest request) {
        TimetableDto dto = dataServiceClient.createTimetable(request);
        return ResponseEntity.ok(ApiResponse.ok("Timetable entry added", dto));
    }

    @PostMapping("/results/{offeringId}/generate")
    public ResponseEntity<ApiResponse<List<ResultDto>>> generateResults(
            @PathVariable Long offeringId) {
        List<ResultDto> results = dataServiceClient.generateResults(offeringId);
        return ResponseEntity.ok(ApiResponse.ok("Results generated", results));
    }
}
