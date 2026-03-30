package com.lms.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AttendanceSessionDto {
    private Long          id;
    private String        topic;
    private LocalDateTime sessionAt;
    private List<Long>    presentStudentIds;

    public AttendanceSessionDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public LocalDateTime getSessionAt() { return sessionAt; }
    public void setSessionAt(LocalDateTime sessionAt) { this.sessionAt = sessionAt; }

    public List<Long> getPresentStudentIds() { return presentStudentIds; }
    public void setPresentStudentIds(List<Long> presentStudentIds) { this.presentStudentIds = presentStudentIds; }
}
