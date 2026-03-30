package com.lms.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MarksEntryDto {
    private Long                   id;
    private AssessmentComponentDto component;
    private UserDto                student;
    private Double                 marksObtained;

    public MarksEntryDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public AssessmentComponentDto getComponent() { return component; }
    public void setComponent(AssessmentComponentDto component) { this.component = component; }

    public UserDto getStudent() { return student; }
    public void setStudent(UserDto student) { this.student = student; }

    public Double getMarksObtained() { return marksObtained; }
    public void setMarksObtained(Double marksObtained) { this.marksObtained = marksObtained; }
}
