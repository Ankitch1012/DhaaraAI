package com.dhaaraai.controller;

import com.dhaaraai.dto.VapiWebhookRequest;
import com.dhaaraai.entity.VapiSession;
import com.dhaaraai.security.UserDetailsImpl;
import com.dhaaraai.service.VapiWebhookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/vapi")
@CrossOrigin(origins = {"http://localhost:3000", "https://vapi.ai"})
public class VapiController {
    
    private static final Logger logger = LoggerFactory.getLogger(VapiController.class);
    
    private final VapiWebhookService vapiWebhookService;
    
    public VapiController(VapiWebhookService vapiWebhookService) {
        this.vapiWebhookService = vapiWebhookService;
    }
    
    /**
     * Vapi Webhook Endpoint
     * POST /api/vapi/webhook
     * 
     * NOTE: In production, add webhook signature verification
     */
    @PostMapping("/webhook")
    public ResponseEntity<Map<String, Object>> handleWebhook(
            @RequestBody VapiWebhookRequest request,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        
        logger.info("🎙️ Received Vapi webhook: sessionId={}, event={}", 
                   request.getSessionId(), request.getEvent());
        
        try {
            // TODO: Phase 2 - Add webhook signature verification
            // String signature = request.getHeader("X-Vapi-Signature");
            // if (!verifySignature(signature, request)) {
            //     return ResponseEntity.status(401).build();
            // }
            
            Long userId = userDetails != null ? userDetails.getId() : null;
            if (userId == null && request.getData() != null && request.getData().containsKey("userId")) {
                userId = Long.parseLong(request.getData().get("userId").toString());
            }
            
            VapiSession session = vapiWebhookService.handleWebhook(request, userId);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("sessionId", session.getSessionId());
            response.put("status", session.getStatus());
            
            if (session.getCaseEntity() != null) {
                response.put("caseId", session.getCaseEntity().getId());
                logger.info("✅ Case created from voice intake: caseId={}", session.getCaseEntity().getId());
            }
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("❌ Error processing Vapi webhook: {}", e.getMessage());
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }
}

