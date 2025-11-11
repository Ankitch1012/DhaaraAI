package com.dhaaraai.dto;

import jakarta.validation.constraints.NotNull;

public class AgoraTokenRequest {
    
    @NotNull(message = "Case ID is required")
    private Long caseId;
    
    private String role = "publisher"; // publisher or subscriber
    
    public AgoraTokenRequest() {}
    
    public Long getCaseId() { return caseId; }
    public void setCaseId(Long caseId) { this.caseId = caseId; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}

