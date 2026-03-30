package com.lms.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class OfferingDto {
    private Long      id;
    private CourseDto course;
    private UserDto   faculty;
    private String    section;

    public OfferingDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public CourseDto getCourse() { return course; }
    public void setCourse(CourseDto course) { this.course = course; }

    public UserDto getFaculty() { return faculty; }
    public void setFaculty(UserDto faculty) { this.faculty = faculty; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
}
