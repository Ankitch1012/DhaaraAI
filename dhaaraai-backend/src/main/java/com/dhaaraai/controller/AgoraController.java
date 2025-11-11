package com.dhaaraai.controller;

import com.dhaaraai.dto.AgoraTokenRequest;
import com.dhaaraai.dto.AgoraTokenResponse;
import com.dhaaraai.security.UserDetailsImpl;
import com.dhaaraai.service.AgoraTokenService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agora")
@CrossOrigin(origins = "http://localhost:3000")
public class AgoraController {
    
    private static final Logger logger = LoggerFactory.getLogger(AgoraController.class);
    
    private final AgoraTokenService agoraTokenService;
    
    public AgoraController(AgoraTokenService agoraTokenService) {
        this.agoraTokenService = agoraTokenService;
    }
    
    /**
     * Generate Agora RTC Token for video/audio calls
     * POST /api/agora/token
     */
    @PostMapping("/token")
    public ResponseEntity<AgoraTokenResponse> generateToken(
            @Valid @RequestBody AgoraTokenRequest request,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        
        logger.info("🎥 Generating Agora token for user: {}, case: {}", 
                   userDetails.getId(), request.getCaseId());
        
        String channelName = "case-" + request.getCaseId();
        Integer uid = userDetails.getId().intValue();
        
        AgoraTokenResponse response = agoraTokenService.generateToken(
            channelName, 
            uid, 
            request.getRole()
        );
        
        return ResponseEntity.ok(response);
    }
}

