package com.lms.api.dto;

import java.util.List;

public class ExamDashboardDto {
    private List<OfferingDto>  offerings;
    private List<TimetableDto> timetables;
    private List<ResultDto>    results;

    public ExamDashboardDto() {}

    public ExamDashboardDto(List<OfferingDto> offerings, List<TimetableDto> timetables, List<ResultDto> results) {
        this.offerings = offerings;
        this.timetables = timetables;
        this.results = results;
    }

    public List<OfferingDto> getOfferings() { return offerings; }
    public void setOfferings(List<OfferingDto> offerings) { this.offerings = offerings; }

    public List<TimetableDto> getTimetables() { return timetables; }
    public void setTimetables(List<TimetableDto> timetables) { this.timetables = timetables; }

    public List<ResultDto> getResults() { return results; }
    public void setResults(List<ResultDto> results) { this.results = results; }
}
