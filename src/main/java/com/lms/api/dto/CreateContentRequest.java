package com.lms.api.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateContentRequest {
    @NotBlank private String title;
    private String description;
    private String filePath;
    private String link;

    public CreateContentRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
}
