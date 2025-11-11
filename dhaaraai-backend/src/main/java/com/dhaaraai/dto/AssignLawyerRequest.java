package com.dhaaraai.dto;

public class AssignLawyerRequest {
    
    private Long lawyerId;
    
    public AssignLawyerRequest() {}
    
    public AssignLawyerRequest(Long lawyerId) {
        this.lawyerId = lawyerId;
    }
    
    public Long getLawyerId() {
        return lawyerId;
    }
    
    public void setLawyerId(Long lawyerId) {
        this.lawyerId = lawyerId;
    }
}

