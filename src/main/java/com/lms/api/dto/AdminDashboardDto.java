package com.lms.api.dto;

public class AdminDashboardDto {
    private long userCount;
    private long courseCount;
    private long offeringCount;

    public AdminDashboardDto() {}

    public AdminDashboardDto(long userCount, long courseCount, long offeringCount) {
        this.userCount = userCount;
        this.courseCount = courseCount;
        this.offeringCount = offeringCount;
    }

    public long getUserCount() { return userCount; }
    public void setUserCount(long userCount) { this.userCount = userCount; }

    public long getCourseCount() { return courseCount; }
    public void setCourseCount(long courseCount) { this.courseCount = courseCount; }

    public long getOfferingCount() { return offeringCount; }
    public void setOfferingCount(long offeringCount) { this.offeringCount = offeringCount; }
}
