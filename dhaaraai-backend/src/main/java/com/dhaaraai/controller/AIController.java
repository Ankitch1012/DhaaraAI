package com.dhaaraai.controller;

import com.dhaaraai.dto.LawyerMatchResponse;
import com.dhaaraai.service.CaseAgentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:3000")
public class AIController {
    
    private static final Logger logger = LoggerFactory.getLogger(AIController.class);
    
    private final CaseAgentService caseAgentService;
    
    public AIController(CaseAgentService caseAgentService) {
        this.caseAgentService = caseAgentService;
    }
    
    /**
     * AI Lawyer Matching Endpoint
     * POST /api/ai/match-lawyers?caseId=123
     */
    @PostMapping("/match-lawyers")
    public ResponseEntity<LawyerMatchResponse> matchLawyers(@RequestParam Long caseId) {
        
        logger.info("🤖 AI Matching request for case ID: {}", caseId);
        
        LawyerMatchResponse response = caseAgentService.matchLawyersForCase(caseId);
        
        logger.info("✅ AI Matching complete: {} matches found", response.getTopMatches().size());
        
        return ResponseEntity.ok(response);
    }
}

