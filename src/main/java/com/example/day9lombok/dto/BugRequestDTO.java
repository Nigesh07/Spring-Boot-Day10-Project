package com.example.day9lombok.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

public class BugRequestDTO {
    @NotBlank(message = "Title is required")
    private String title;
    private String description;

    @NotBlank(message ="Status is required")
    private String status;

    @NotBlank( message ="Priority is required")
    private String priority;

   @NotNull(message = "Project ID is required")
        private Integer projectId;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    
}
