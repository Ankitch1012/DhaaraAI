package com.dhaaraai.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIServiceConfig {
    
    // Vapi Configuration
    @Value("${vapi.api.key}")
    private String vapiApiKey;
    
    @Value("${vapi.assistant.id}")
    private String vapiAssistantId;
    
    @Value("${vapi.webhook.secret}")
    private String vapiWebhookSecret;
    
    // Agora Configuration
    @Value("${agora.app.id}")
    private String agoraAppId;
    
    @Value("${agora.app.certificate}")
    private String agoraAppCertificate;
    
    @Value("${agora.token.expiration}")
    private int agoraTokenExpiration;
    
    // OpenAI Configuration
    @Value("${openai.api.key}")
    private String openaiApiKey;
    
    @Value("${openai.model}")
    private String openaiModel;
    
    @Value("${openai.enabled}")
    private boolean openaiEnabled;
    
    // Document Configuration
    @Value("${documents.storage.path}")
    private String documentsStoragePath;
    
    @Value("${documents.base.url}")
    private String documentsBaseUrl;
    
    // Getters
    public String getVapiApiKey() { return vapiApiKey; }
    public String getVapiAssistantId() { return vapiAssistantId; }
    public String getVapiWebhookSecret() { return vapiWebhookSecret; }
    public String getAgoraAppId() { return agoraAppId; }
    public String getAgoraAppCertificate() { return agoraAppCertificate; }
    public int getAgoraTokenExpiration() { return agoraTokenExpiration; }
    public String getOpenaiApiKey() { return openaiApiKey; }
    public String getOpenaiModel() { return openaiModel; }
    public boolean isOpenaiEnabled() { return openaiEnabled; }
    public String getDocumentsStoragePath() { return documentsStoragePath; }
    public String getDocumentsBaseUrl() { return documentsBaseUrl; }
}

