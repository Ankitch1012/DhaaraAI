package com.dhaaraai.dto;

public class AgoraTokenResponse {
    private String token;
    private String channelName;
    private String appId;
    private Integer uid;
    private Long expirationTime;
    
    public AgoraTokenResponse() {}
    
    public AgoraTokenResponse(String token, String channelName, String appId, Integer uid, Long expirationTime) {
        this.token = token;
        this.channelName = channelName;
        this.appId = appId;
        this.uid = uid;
        this.expirationTime = expirationTime;
    }
    
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    
    public String getChannelName() { return channelName; }
    public void setChannelName(String channelName) { this.channelName = channelName; }
    
    public String getAppId() { return appId; }
    public void setAppId(String appId) { this.appId = appId; }
    
    public Integer getUid() { return uid; }
    public void setUid(Integer uid) { this.uid = uid; }
    
    public Long getExpirationTime() { return expirationTime; }
    public void setExpirationTime(Long expirationTime) { this.expirationTime = expirationTime; }
}

