package com.lms.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateTimetableRequest {
    @NotNull  private Long   offeringId;
    @NotBlank private String examAt;
    @NotBlank private String venue;

    public CreateTimetableRequest() {}

    public Long getOfferingId() { return offeringId; }
    public void setOfferingId(Long offeringId) { this.offeringId = offeringId; }

    public String getExamAt() { return examAt; }
    public void setExamAt(String examAt) { this.examAt = examAt; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }
}
