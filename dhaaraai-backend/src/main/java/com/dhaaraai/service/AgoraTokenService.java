package com.dhaaraai.service;

import com.dhaaraai.config.AIServiceConfig;
import com.dhaaraai.dto.AgoraTokenResponse;
import io.agora.media.RtcTokenBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AgoraTokenService {
    
    private static final Logger logger = LoggerFactory.getLogger(AgoraTokenService.class);
    
    private final AIServiceConfig config;
    
    public AgoraTokenService(AIServiceConfig config) {
        this.config = config;
    }
    
    /**
     * Generate Agora RTC Token for video/audio calls
     * @param channelName The channel name (case ID)
     * @param uid User ID
     * @param role publisher or subscriber
     * @return AgoraTokenResponse with token and details
     */
    public AgoraTokenResponse generateToken(String channelName, Integer uid, String role) {
        try {
            String appId = config.getAgoraAppId();
            String appCertificate = config.getAgoraAppCertificate();
            int expirationTimeInSeconds = config.getAgoraTokenExpiration();
            
            int timestamp = (int)(System.currentTimeMillis() / 1000 + expirationTimeInSeconds);
            
            // Determine role privilege
            RtcTokenBuilder.Role rolePrivilege = role.equalsIgnoreCase("subscriber") 
                ? RtcTokenBuilder.Role.Role_Subscriber 
                : RtcTokenBuilder.Role.Role_Publisher;
            
            // Generate token using Agora SDK
            RtcTokenBuilder tokenBuilder = new RtcTokenBuilder();
            String token = tokenBuilder.buildTokenWithUid(
                appId, 
                appCertificate, 
                channelName, 
                uid, 
                rolePrivilege, 
                timestamp
            );
            
            logger.info("Generated Agora token for channel: {}, uid: {}, role: {}", 
                       channelName, uid, role);
            
            return new AgoraTokenResponse(
                token, 
                channelName, 
                appId, 
                uid, 
                (long)timestamp * 1000
            );
            
        } catch (Exception e) {
            logger.error("Error generating Agora token: {}", e.getMessage());
            
            // Return mock token for development/testing
            logger.warn("Returning mock token for development");
            return new AgoraTokenResponse(
                "mock_agora_token_" + System.currentTimeMillis(),
                channelName,
                config.getAgoraAppId(),
                uid,
                System.currentTimeMillis() + (config.getAgoraTokenExpiration() * 1000L)
            );
        }
    }
}

