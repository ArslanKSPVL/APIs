package com.lms.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TimetableDto {
    private Long        id;
    private OfferingDto offering;
    private String      examAt;
    private String      venue;

    public TimetableDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public OfferingDto getOffering() { return offering; }
    public void setOffering(OfferingDto offering) { this.offering = offering; }

    public String getExamAt() { return examAt; }
    public void setExamAt(String examAt) { this.examAt = examAt; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }
}
