package com.lms.api.dto;

import java.util.List;

public class SaveAttendanceRequest {
    private String     topic;
    private List<Long> presentIds;

    public SaveAttendanceRequest() {}

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public List<Long> getPresentIds() { return presentIds; }
    public void setPresentIds(List<Long> presentIds) { this.presentIds = presentIds; }
}
