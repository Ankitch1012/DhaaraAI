package com.dhaaraai.dto;

import com.dhaaraai.entity.Case;
import jakarta.validation.constraints.NotBlank;

public class CaseRequest {
    
    @NotBlank(message = "Title is required")
    private String title;
    
    @NotBlank(message = "Description is required")
    private String description;
    
    @NotBlank(message = "Category is required")
    private String category;
    
    private Case.CasePriority priority = Case.CasePriority.MEDIUM;
    
    private String location;
    
    public CaseRequest() {}
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public Case.CasePriority getPriority() { return priority; }
    public void setPriority(Case.CasePriority priority) { this.priority = priority; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
