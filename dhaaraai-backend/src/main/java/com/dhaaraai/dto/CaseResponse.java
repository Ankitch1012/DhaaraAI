package com.dhaaraai.dto;

import com.dhaaraai.entity.Case;

import java.time.LocalDateTime;

public class CaseResponse {
    private Long id;
    private String title;
    private String description;
    private String category;
    private Case.CaseStatus status;
    private Case.CasePriority priority;
    private String location;
    private Long citizenId;
    private String citizenName;
    private Long lawyerId;
    private String lawyerName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public CaseResponse() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public Case.CaseStatus getStatus() { return status; }
    public void setStatus(Case.CaseStatus status) { this.status = status; }
    
    public Case.CasePriority getPriority() { return priority; }
    public void setPriority(Case.CasePriority priority) { this.priority = priority; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public Long getCitizenId() { return citizenId; }
    public void setCitizenId(Long citizenId) { this.citizenId = citizenId; }
    
    public String getCitizenName() { return citizenName; }
    public void setCitizenName(String citizenName) { this.citizenName = citizenName; }
    
    public Long getLawyerId() { return lawyerId; }
    public void setLawyerId(Long lawyerId) { this.lawyerId = lawyerId; }
    
    public String getLawyerName() { return lawyerName; }
    public void setLawyerName(String lawyerName) { this.lawyerName = lawyerName; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
