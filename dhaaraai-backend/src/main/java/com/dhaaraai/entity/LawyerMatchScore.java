package com.dhaaraai.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "lawyer_match_scores")
public class LawyerMatchScore {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "case_id", nullable = false)
    private Case caseEntity;
    
    @ManyToOne
    @JoinColumn(name = "lawyer_id", nullable = false)
    private Lawyer lawyer;
    
    @Column(nullable = false)
    private Double matchScore;
    
    @Column(columnDefinition = "TEXT")
    private String matchExplanation;
    
    @Column(columnDefinition = "TEXT")
    private String identifiedDomain;
    
    @Column(columnDefinition = "TEXT")
    private String keyEntities;
    
    @Column(nullable = false)
    private Boolean aiGenerated = true;
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    public LawyerMatchScore() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Case getCaseEntity() { return caseEntity; }
    public void setCaseEntity(Case caseEntity) { this.caseEntity = caseEntity; }
    
    public Lawyer getLawyer() { return lawyer; }
    public void setLawyer(Lawyer lawyer) { this.lawyer = lawyer; }
    
    public Double getMatchScore() { return matchScore; }
    public void setMatchScore(Double matchScore) { this.matchScore = matchScore; }
    
    public String getMatchExplanation() { return matchExplanation; }
    public void setMatchExplanation(String matchExplanation) { this.matchExplanation = matchExplanation; }
    
    public String getIdentifiedDomain() { return identifiedDomain; }
    public void setIdentifiedDomain(String identifiedDomain) { this.identifiedDomain = identifiedDomain; }
    
    public String getKeyEntities() { return keyEntities; }
    public void setKeyEntities(String keyEntities) { this.keyEntities = keyEntities; }
    
    public Boolean getAiGenerated() { return aiGenerated; }
    public void setAiGenerated(Boolean aiGenerated) { this.aiGenerated = aiGenerated; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

