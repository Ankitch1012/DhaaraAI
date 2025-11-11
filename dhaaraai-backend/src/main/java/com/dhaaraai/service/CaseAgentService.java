package com.dhaaraai.service;

import com.dhaaraai.dto.LawyerMatchResponse;
import com.dhaaraai.entity.Case;
import com.dhaaraai.entity.Lawyer;
import com.dhaaraai.entity.LawyerMatchScore;
import com.dhaaraai.repository.CaseRepository;
import com.dhaaraai.repository.LawyerMatchScoreRepository;
import com.dhaaraai.repository.LawyerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * CaseAgentService - Agentic AI Architecture for Lawyer Matching
 * 
 * Simulates a sophisticated AI agent that:
 * 1. Analyzes case description using NLP (mock LLM call)
 * 2. Identifies legal domain and key entities
 * 3. Matches against lawyer specializations
 * 4. Calculates match scores with explanations
 * 5. Returns top 3 recommended lawyers
 */
@Service
public class CaseAgentService {
    
    private static final Logger logger = LoggerFactory.getLogger(CaseAgentService.class);
    
    private final CaseRepository caseRepository;
    private final LawyerRepository lawyerRepository;
    private final LawyerMatchScoreRepository matchScoreRepository;
    
    public CaseAgentService(CaseRepository caseRepository,
                           LawyerRepository lawyerRepository,
                           LawyerMatchScoreRepository matchScoreRepository) {
        this.caseRepository = caseRepository;
        this.lawyerRepository = lawyerRepository;
        this.matchScoreRepository = matchScoreRepository;
    }
    
    /**
     * Main AI Matching Pipeline
     */
    @Transactional
    public LawyerMatchResponse matchLawyersForCase(Long caseId) {
        logger.info("🤖 Starting AI Matching for case ID: {}", caseId);
        
        Case caseEntity = caseRepository.findById(caseId)
            .orElseThrow(() -> new RuntimeException("Case not found"));
        
        // STEP 1: NLP Analysis (Mock LLM Call)
        NLPAnalysisResult nlpResult = analyzeWithMockLLM(caseEntity);
        logger.info("✅ NLP Analysis: Domain={}, Entities={}", 
                   nlpResult.identifiedDomain, nlpResult.keyEntities);
        
        // STEP 2: Retrieve all lawyers
        List<Lawyer> allLawyers = lawyerRepository.findAll();
        logger.info("📋 Found {} lawyers in database", allLawyers.size());
        
        // STEP 3: Calculate match scores for each lawyer
        List<LawyerMatchScore> matchScores = new ArrayList<>();
        for (Lawyer lawyer : allLawyers) {
            LawyerMatchScore score = calculateMatchScore(caseEntity, lawyer, nlpResult);
            matchScores.add(score);
            matchScoreRepository.save(score);
        }
        
        // STEP 4: Sort and get top 3 matches
        List<LawyerMatchScore> topMatches = matchScores.stream()
            .sorted((a, b) -> Double.compare(b.getMatchScore(), a.getMatchScore()))
            .limit(3)
            .collect(Collectors.toList());
        
        logger.info("🎯 Top {} matches found", topMatches.size());
        
        // STEP 5: Build response
        return buildMatchResponse(caseEntity, nlpResult, topMatches);
    }
    
    /**
     * STEP 1: Mock LLM Analysis
     * TODO: Replace with actual OpenAI GPT-4 API call in Phase 2
     */
    private NLPAnalysisResult analyzeWithMockLLM(Case caseEntity) {
        logger.info("🔍 Analyzing case description with mock LLM...");
        
        String description = caseEntity.getDescription().toLowerCase();
        String category = caseEntity.getCategory().toLowerCase();
        
        NLPAnalysisResult result = new NLPAnalysisResult();
        
        // Mock domain identification based on keywords
        if (description.contains("property") || description.contains("land") || 
            description.contains("house") || description.contains("rent") ||
            category.contains("property")) {
            result.identifiedDomain = "Property Law";
            result.keyEntities = Arrays.asList("property dispute", "rental agreement", "landlord");
            result.userObjective = "Resolve property-related legal issue";
            
        } else if (description.contains("criminal") || description.contains("theft") || 
                   description.contains("fraud") || category.contains("criminal")) {
            result.identifiedDomain = "Criminal Law";
            result.keyEntities = Arrays.asList("criminal charge", "defense", "investigation");
            result.userObjective = "Criminal defense or prosecution";
            
        } else if (description.contains("divorce") || description.contains("custody") || 
                   description.contains("marriage") || category.contains("family")) {
            result.identifiedDomain = "Family Law";
            result.keyEntities = Arrays.asList("divorce", "child custody", "alimony");
            result.userObjective = "Resolve family legal matter";
            
        } else if (description.contains("contract") || description.contains("agreement") || 
                   category.contains("contract")) {
            result.identifiedDomain = "Contract Law";
            result.keyEntities = Arrays.asList("contract dispute", "breach of contract");
            result.userObjective = "Contract review or dispute resolution";
            
        } else {
            result.identifiedDomain = "General Legal Consultation";
            result.keyEntities = Arrays.asList("legal advice", "consultation");
            result.userObjective = "General legal guidance";
        }
        
        // TODO: Phase 2 - Replace with actual GPT-4 call:
        // String prompt = "Analyze this legal case and identify the legal domain and key entities: " + description;
        // OpenAI API call here
        
        return result;
    }
    
    /**
     * STEP 3: Calculate Match Score for a lawyer
     */
    private LawyerMatchScore calculateMatchScore(Case caseEntity, Lawyer lawyer, NLPAnalysisResult nlpResult) {
        double score = 0.0;
        StringBuilder explanation = new StringBuilder();
        
        // Factor 1: Specialization Match (60% weight)
        boolean hasMatchingSpecialization = lawyer.getSpecializations().stream()
            .anyMatch(spec -> spec.equalsIgnoreCase(nlpResult.identifiedDomain) ||
                             nlpResult.identifiedDomain.toLowerCase().contains(spec.toLowerCase()));
        
        if (hasMatchingSpecialization) {
            score += 0.60;
            explanation.append("✓ Specialized in ").append(nlpResult.identifiedDomain).append(". ");
        }
        
        // Factor 2: Experience (20% weight)
        int experienceYears = lawyer.getExperienceYears();
        if (experienceYears >= 10) {
            score += 0.20;
            explanation.append("✓ ").append(experienceYears).append("+ years of experience. ");
        } else if (experienceYears >= 5) {
            score += 0.10;
            explanation.append("✓ ").append(experienceYears).append(" years of experience. ");
        }
        
        // Factor 3: Rating (10% weight)
        if (lawyer.getRatingAvg() >= 4.0) {
            score += 0.10;
            explanation.append("✓ Excellent rating (").append(lawyer.getRatingAvg()).append("/5). ");
        }
        
        // Factor 4: Verification Status (10% weight)
        if (lawyer.getIsVerified()) {
            score += 0.10;
            explanation.append("✓ Verified lawyer. ");
        }
        
        // Create match score entity
        LawyerMatchScore matchScore = new LawyerMatchScore();
        matchScore.setCaseEntity(caseEntity);
        matchScore.setLawyer(lawyer);
        matchScore.setMatchScore(score);
        matchScore.setMatchExplanation(explanation.toString().trim());
        matchScore.setIdentifiedDomain(nlpResult.identifiedDomain);
        matchScore.setKeyEntities(String.join(", ", nlpResult.keyEntities));
        matchScore.setAiGenerated(true);
        
        return matchScore;
    }
    
    /**
     * STEP 5: Build final response
     */
    private LawyerMatchResponse buildMatchResponse(Case caseEntity, NLPAnalysisResult nlpResult, 
                                                   List<LawyerMatchScore> topMatches) {
        LawyerMatchResponse response = new LawyerMatchResponse();
        response.setCaseId(caseEntity.getId());
        response.setIdentifiedDomain(nlpResult.identifiedDomain);
        response.setKeyEntities(String.join(", ", nlpResult.keyEntities));
        
        List<LawyerMatchResponse.MatchedLawyer> matchedLawyers = topMatches.stream()
            .map(this::convertToMatchedLawyer)
            .collect(Collectors.toList());
        
        response.setTopMatches(matchedLawyers);
        
        return response;
    }
    
    private LawyerMatchResponse.MatchedLawyer convertToMatchedLawyer(LawyerMatchScore matchScore) {
        Lawyer lawyer = matchScore.getLawyer();
        
        LawyerMatchResponse.MatchedLawyer matched = new LawyerMatchResponse.MatchedLawyer();
        matched.setLawyerId(lawyer.getId());
        matched.setLawyerName(lawyer.getUser().getFullName());
        matched.setEmail(lawyer.getUser().getEmail());
        matched.setPhone(lawyer.getUser().getPhone());
        matched.setMatchScore(matchScore.getMatchScore());
        matched.setMatchExplanation(matchScore.getMatchExplanation());
        matched.setExperienceYears(lawyer.getExperienceYears());
        matched.setSpecializations(new ArrayList<>(lawyer.getSpecializations()));
        
        return matched;
    }
    
    /**
     * Internal class for NLP Analysis Result
     */
    private static class NLPAnalysisResult {
        String identifiedDomain;
        List<String> keyEntities;
        String userObjective;
    }
}

