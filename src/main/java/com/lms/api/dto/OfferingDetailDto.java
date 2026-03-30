package com.lms.api.dto;

import java.util.List;

public class OfferingDetailDto {
    private OfferingDto                  offering;
    private List<ContentDto>             contents;
    private List<AnnouncementDto>        announcements;
    private List<AssignmentDto>          assignments;
    private List<EnrollmentDto>          enrollments;
    private List<AttendanceSessionDto>   attendanceSessions;
    private List<AssessmentComponentDto> components;

    public OfferingDetailDto() {}

    public OfferingDetailDto(OfferingDto offering, List<ContentDto> contents,
                             List<AnnouncementDto> announcements, List<AssignmentDto> assignments,
                             List<EnrollmentDto> enrollments, List<AttendanceSessionDto> attendanceSessions,
                             List<AssessmentComponentDto> components) {
        this.offering = offering;
        this.contents = contents;
        this.announcements = announcements;
        this.assignments = assignments;
        this.enrollments = enrollments;
        this.attendanceSessions = attendanceSessions;
        this.components = components;
    }

    public OfferingDto getOffering() { return offering; }
    public void setOffering(OfferingDto offering) { this.offering = offering; }

    public List<ContentDto> getContents() { return contents; }
    public void setContents(List<ContentDto> contents) { this.contents = contents; }

    public List<AnnouncementDto> getAnnouncements() { return announcements; }
    public void setAnnouncements(List<AnnouncementDto> announcements) { this.announcements = announcements; }

    public List<AssignmentDto> getAssignments() { return assignments; }
    public void setAssignments(List<AssignmentDto> assignments) { this.assignments = assignments; }

    public List<EnrollmentDto> getEnrollments() { return enrollments; }
    public void setEnrollments(List<EnrollmentDto> enrollments) { this.enrollments = enrollments; }

    public List<AttendanceSessionDto> getAttendanceSessions() { return attendanceSessions; }
    public void setAttendanceSessions(List<AttendanceSessionDto> attendanceSessions) { this.attendanceSessions = attendanceSessions; }

    public List<AssessmentComponentDto> getComponents() { return components; }
    public void setComponents(List<AssessmentComponentDto> components) { this.components = components; }
}
