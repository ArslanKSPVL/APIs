package com.lms.api.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateAnnouncementRequest {
    @NotBlank private String title;
    @NotBlank private String message;

    public CreateAnnouncementRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
