package com.lms.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EnrollmentDto {
    private Long        id;
    private OfferingDto offering;
    private UserDto     student;

    public EnrollmentDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public OfferingDto getOffering() { return offering; }
    public void setOffering(OfferingDto offering) { this.offering = offering; }

    public UserDto getStudent() { return student; }
    public void setStudent(UserDto student) { this.student = student; }
}
