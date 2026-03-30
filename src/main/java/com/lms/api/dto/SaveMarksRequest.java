package com.lms.api.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class SaveMarksRequest {
    @NotNull private Long           componentId;
    private List<MarkEntry> marks;

    public SaveMarksRequest() {}

    public Long getComponentId() { return componentId; }
    public void setComponentId(Long componentId) { this.componentId = componentId; }

    public List<MarkEntry> getMarks() { return marks; }
    public void setMarks(List<MarkEntry> marks) { this.marks = marks; }

    public static class MarkEntry {
        private Long   studentId;
        private Double marksObtained;

        public MarkEntry() {}

        public Long getStudentId() { return studentId; }
        public void setStudentId(Long studentId) { this.studentId = studentId; }

        public Double getMarksObtained() { return marksObtained; }
        public void setMarksObtained(Double marksObtained) { this.marksObtained = marksObtained; }
    }
}
