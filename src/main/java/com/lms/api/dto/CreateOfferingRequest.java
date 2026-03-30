package com.lms.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateOfferingRequest {
    @NotNull  private Long   courseId;
    @NotNull  private Long   facultyId;
    @NotBlank private String section;

    public CreateOfferingRequest() {}

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public Long getFacultyId() { return facultyId; }
    public void setFacultyId(Long facultyId) { this.facultyId = facultyId; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
}
