package com.dhaaraai.dto;

import java.util.List;

public class LawyerMatchResponse {
    private Long caseId;
    private String identifiedDomain;
    private String keyEntities;
    private List<MatchedLawyer> topMatches;
    
    public LawyerMatchResponse() {}
    
    public Long getCaseId() { return caseId; }
    public void setCaseId(Long caseId) { this.caseId = caseId; }
    
    public String getIdentifiedDomain() { return identifiedDomain; }
    public void setIdentifiedDomain(String identifiedDomain) { this.identifiedDomain = identifiedDomain; }
    
    public String getKeyEntities() { return keyEntities; }
    public void setKeyEntities(String keyEntities) { this.keyEntities = keyEntities; }
    
    public List<MatchedLawyer> getTopMatches() { return topMatches; }
    public void setTopMatches(List<MatchedLawyer> topMatches) { this.topMatches = topMatches; }
    
    public static class MatchedLawyer {
        private Long lawyerId;
        private String lawyerName;
        private String email;
        private String phone;
        private Double matchScore;
        private String matchExplanation;
        private Integer experienceYears;
        private List<String> specializations;
        
        public MatchedLawyer() {}
        
        public Long getLawyerId() { return lawyerId; }
        public void setLawyerId(Long lawyerId) { this.lawyerId = lawyerId; }
        
        public String getLawyerName() { return lawyerName; }
        public void setLawyerName(String lawyerName) { this.lawyerName = lawyerName; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
        
        public Double getMatchScore() { return matchScore; }
        public void setMatchScore(Double matchScore) { this.matchScore = matchScore; }
        
        public String getMatchExplanation() { return matchExplanation; }
        public void setMatchExplanation(String matchExplanation) { this.matchExplanation = matchExplanation; }
        
        public Integer getExperienceYears() { return experienceYears; }
        public void setExperienceYears(Integer experienceYears) { this.experienceYears = experienceYears; }
        
        public List<String> getSpecializations() { return specializations; }
        public void setSpecializations(List<String> specializations) { this.specializations = specializations; }
    }
}

