package com.lms.api.controller;

import com.lms.api.client.DataServiceClient;
import com.lms.api.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/iqac")
@RequiredArgsConstructor
@PreAuthorize("hasRole('IQAC')")
public class IqacController {

    private  DataServiceClient dataServiceClient;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<Map<String, Long>>> dashboard() {
        return ResponseEntity.ok(ApiResponse.ok(dataServiceClient.getStats()));
    }
}
