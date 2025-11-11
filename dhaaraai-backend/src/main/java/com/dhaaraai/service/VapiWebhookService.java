package com.dhaaraai.service;

import com.dhaaraai.dto.VapiWebhookRequest;
import com.dhaaraai.entity.Case;
import com.dhaaraai.entity.User;
import com.dhaaraai.entity.VapiSession;
import com.dhaaraai.repository.CaseRepository;
import com.dhaaraai.repository.UserRepository;
import com.dhaaraai.repository.VapiSessionRepository;
import com.dhaaraai.security.UserDetailsImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class VapiWebhookService {
    
    private static final Logger logger = LoggerFactory.getLogger(VapiWebhookService.class);
    
    private final VapiSessionRepository vapiSessionRepository;
    private final CaseRepository caseRepository;
    private final UserRepository userRepository;
    private final CaseAgentService caseAgentService;
    
    public VapiWebhookService(VapiSessionRepository vapiSessionRepository,
                             CaseRepository caseRepository,
                             UserRepository userRepository,
                             CaseAgentService caseAgentService) {
        this.vapiSessionRepository = vapiSessionRepository;
        this.caseRepository = caseRepository;
        this.userRepository = userRepository;
        this.caseAgentService = caseAgentService;
    }
    
    @Transactional
    public VapiSession handleWebhook(VapiWebhookRequest request, Long userId) {
        logger.info("Processing Vapi webhook for session: {}, event: {}", 
                   request.getSessionId(), request.getEvent());
        
        // Find or create session
        VapiSession session = vapiSessionRepository.findBySessionId(request.getSessionId())
            .orElseGet(() -> createNewSession(request.getSessionId(), userId));
        
        // Update session based on event
        switch (request.getEvent()) {
            case "call.started":
                session.setStatus(VapiSession.SessionStatus.IN_PROGRESS);
                break;
                
            case "call.ended":
            case "session.completed":
                session.setStatus(VapiSession.SessionStatus.COMPLETED);
                session.setTranscript(request.getTranscript());
                session.setDurationSeconds(request.getDurationSeconds());
                session.setCompletedAt(LocalDateTime.now());
                
                // Process transcript and create case
                if (request.getTranscript() != null && !request.getTranscript().isEmpty()) {
                    Case createdCase = processTranscriptAndCreateCase(session, request.getTranscript());
                    session.setCaseEntity(createdCase);
                    
                    // Trigger AI matching
                    caseAgentService.matchLawyersForCase(createdCase.getId());
                }
                break;
                
            case "call.failed":
                session.setStatus(VapiSession.SessionStatus.FAILED);
                break;
        }
        
        return vapiSessionRepository.save(session);
    }
    
    private VapiSession createNewSession(String sessionId, Long userId) {
        VapiSession session = new VapiSession();
        session.setSessionId(sessionId);
        session.setStatus(VapiSession.SessionStatus.STARTED);
        
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        session.setUser(user);
        
        return session;
    }
    
    private Case processTranscriptAndCreateCase(VapiSession session, String transcript) {
        logger.info("Processing transcript to create case for session: {}", session.getSessionId());
        
        // TODO: Phase 2 - Use actual NLP to extract case details from transcript
        // For now, create case with transcript as description
        
        Case caseEntity = new Case();
        caseEntity.setCitizen(session.getUser());
        caseEntity.setTitle("Case from Voice Intake - " + LocalDateTime.now());
        caseEntity.setDescription(transcript);
        caseEntity.setCategory("General"); // TODO: Extract from transcript
        caseEntity.setStatus(Case.CaseStatus.OPEN);
        caseEntity.setPriority(Case.CasePriority.MEDIUM);
        
        // Save extracted data
        session.setExtractedData(extractStructuredData(transcript));
        
        return caseRepository.save(caseEntity);
    }
    
    private String extractStructuredData(String transcript) {
        // TODO: Phase 2 - Use GPT-4 to extract structured data
        // Mock implementation for now
        return "{\"intent\": \"legal_consultation\", \"entities\": [\"property\", \"dispute\"]}";
    }
}

