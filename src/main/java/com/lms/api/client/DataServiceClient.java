package com.lms.api.client;

import com.lms.api.dto.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Feign client – every method maps to a REST endpoint on data-service (port 8081).
 * The api-gateway calls these methods instead of talking to the DB directly.
 */
@FeignClient(name = "data-service", url = "${data-service.url}")
public interface DataServiceClient {

    // ── Users ─────────────────────────────────────────────────────────────────
    @GetMapping("/internal/users")
    List<UserDto> getAllUsers();

    @GetMapping("/internal/users/{id}")
    UserDto getUserById(@PathVariable Long id);

    @GetMapping("/internal/users/username/{username}")
    UserDto getUserByUsername(@PathVariable String username);

    @PostMapping("/internal/auth/verify")
    UserDto verifyCredentials(@RequestBody java.util.Map<String, String> credentials);
    @PostMapping("/internal/users")
    UserDto createUser(@RequestBody CreateUserRequest request);

    @GetMapping("/internal/users/role/{role}")
    List<UserDto> getUsersByRole(@PathVariable String role);

    // ── Courses ───────────────────────────────────────────────────────────────
    @GetMapping("/internal/courses")
    List<CourseDto> getAllCourses();

    @GetMapping("/internal/courses/{id}")
    CourseDto getCourseById(@PathVariable Long id);

    @PostMapping("/internal/courses")
    CourseDto createCourse(@RequestBody CreateCourseRequest request);

    // ── Offerings ─────────────────────────────────────────────────────────────
    @GetMapping("/internal/offerings")
    List<OfferingDto> getAllOfferings();

    @GetMapping("/internal/offerings/{id}")
    OfferingDto getOfferingById(@PathVariable Long id);

    @GetMapping("/internal/offerings/faculty/{facultyId}")
    List<OfferingDto> getOfferingsByFaculty(@PathVariable Long facultyId);

    @PostMapping("/internal/offerings")
    OfferingDto createOffering(@RequestBody CreateOfferingRequest request);

    @DeleteMapping("/internal/offerings/{id}")
    void deleteOffering(@PathVariable Long id);

    // ── Enrollments ───────────────────────────────────────────────────────────
    @GetMapping("/internal/enrollments/student/{studentId}")
    List<EnrollmentDto> getEnrollmentsByStudent(@PathVariable Long studentId);

    @GetMapping("/internal/enrollments/offering/{offeringId}")
    List<EnrollmentDto> getEnrollmentsByOffering(@PathVariable Long offeringId);

    @PostMapping("/internal/enrollments/offering/{offeringId}/student/{studentId}")
    EnrollmentDto enroll(@PathVariable Long offeringId, @PathVariable Long studentId);

    // ── Content ───────────────────────────────────────────────────────────────
    @GetMapping("/internal/offerings/{offeringId}/contents")
    List<ContentDto> getContents(@PathVariable Long offeringId);

    @PostMapping("/internal/offerings/{offeringId}/contents")
    ContentDto createContent(@PathVariable Long offeringId, @RequestBody CreateContentRequest request);

    @DeleteMapping("/internal/contents/{id}")
    void deleteContent(@PathVariable Long id);

    // ── Announcements ─────────────────────────────────────────────────────────
    @GetMapping("/internal/offerings/{offeringId}/announcements")
    List<AnnouncementDto> getAnnouncements(@PathVariable Long offeringId);

    @PostMapping("/internal/offerings/{offeringId}/announcements")
    AnnouncementDto createAnnouncement(@PathVariable Long offeringId,
                                       @RequestBody CreateAnnouncementRequest request);

    // ── Assignments ───────────────────────────────────────────────────────────
    @GetMapping("/internal/offerings/{offeringId}/assignments")
    List<AssignmentDto> getAssignments(@PathVariable Long offeringId);

    @PostMapping("/internal/offerings/{offeringId}/assignments")
    AssignmentDto createAssignment(@PathVariable Long offeringId,
                                   @RequestBody CreateAssignmentRequest request);

    // ── Attendance ────────────────────────────────────────────────────────────
    @GetMapping("/internal/offerings/{offeringId}/attendance")
    List<AttendanceSessionDto> getAttendanceSessions(@PathVariable Long offeringId);

    @PostMapping("/internal/offerings/{offeringId}/attendance")
    AttendanceSessionDto saveAttendance(@PathVariable Long offeringId,
                                        @RequestBody SaveAttendanceRequest request);

    @GetMapping("/internal/attendance/student/{studentId}")
    List<AttendanceSessionDto> getStudentAttendance(@PathVariable Long studentId);

    // ── Assessment Components ─────────────────────────────────────────────────
    @GetMapping("/internal/offerings/{offeringId}/components")
    List<AssessmentComponentDto> getComponents(@PathVariable Long offeringId);

    @PostMapping("/internal/offerings/{offeringId}/components")
    AssessmentComponentDto createComponent(@PathVariable Long offeringId,
                                           @RequestBody CreateComponentRequest request);

    // ── Marks ─────────────────────────────────────────────────────────────────
    @GetMapping("/internal/marks/student/{studentId}")
    List<MarksEntryDto> getStudentMarks(@PathVariable Long studentId);

    @PostMapping("/internal/offerings/{offeringId}/marks")
    List<MarksEntryDto> saveMarks(@PathVariable Long offeringId,
                                  @RequestBody SaveMarksRequest request);

    // ── Exam Timetable ────────────────────────────────────────────────────────
    @GetMapping("/internal/timetables")
    List<TimetableDto> getAllTimetables();

    @PostMapping("/internal/timetables")
    TimetableDto createTimetable(@RequestBody CreateTimetableRequest request);

    // ── Results ───────────────────────────────────────────────────────────────
    @GetMapping("/internal/results")
    List<ResultDto> getAllResults();

    @GetMapping("/internal/results/student/{studentId}")
    List<ResultDto> getResultsByStudent(@PathVariable Long studentId);

    @PostMapping("/internal/results/offering/{offeringId}/generate")
    List<ResultDto> generateResults(@PathVariable Long offeringId);

    // ── Stats ─────────────────────────────────────────────────────────────────
    @GetMapping("/internal/stats")
    Map<String, Long> getStats();
}
