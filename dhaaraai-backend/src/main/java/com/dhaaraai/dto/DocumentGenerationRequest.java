package com.dhaaraai.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.Map;

public class DocumentGenerationRequest {
    
    @NotBlank(message = "Document type is required")
    private String documentType;
    
    private Long caseId;
    
    private Map<String, Object> userDetails;
    
    public DocumentGenerationRequest() {}
    
    public String getDocumentType() { return documentType; }
    public void setDocumentType(String documentType) { this.documentType = documentType; }
    
    public Long getCaseId() { return caseId; }
    public void setCaseId(Long caseId) { this.caseId = caseId; }
    
    public Map<String, Object> getUserDetails() { return userDetails; }
    public void setUserDetails(Map<String, Object> userDetails) { this.userDetails = userDetails; }
}

