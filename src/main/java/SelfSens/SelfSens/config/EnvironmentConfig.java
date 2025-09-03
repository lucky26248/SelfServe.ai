package SelfSens.SelfSens.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EnvironmentConfig {
    
    @Value("${GOOGLE_API_KEY:}")
    private String googleApiKey ;
    
    @Value("${GEMINI_MODEL:gemini-2.0-flash}")
    private String geminiModel;
    
    @Value("${GEMINI_TEMPERATURE:0.7}")
    private Double geminiTemperature;
    
    @Value("${GEMINI_MAX_TOKENS:1000}")
    private Integer geminiMaxTokens;
    
<<<<<<< HEAD
=======
    @Value("${GEMINI_BASE_URL:https://generativelanguage.googleapis.com/v1beta/models}")
    private String geminiBaseUrl;
    
    @Value("${GEMINI_ENDPOINT:generateContent}")
    private String geminiEndpoint;
    
>>>>>>> sweeger_setup
    @Value("${AI_PROVIDER:gemini}")
    private String aiProvider;

    @Value("${API_AUTH_TOKEN:}")
    private String authToken;
<<<<<<< HEAD
=======

    @Value("${DEFAULT_USER_NAME:}")
    private String defaultUserName;
>>>>>>> sweeger_setup
    
    public String getGoogleApiKey() {
        return googleApiKey;
    }

    public String getAuthToken() { return authToken; }
    
    public String getGeminiModel() {
        return geminiModel;
    }
    
    public Double getGeminiTemperature() {
        return geminiTemperature;
    }
    
    public Integer getGeminiMaxTokens() {
        return geminiMaxTokens;
    }
    
<<<<<<< HEAD
    public String getAiProvider() {
        return aiProvider;
    }
=======
    public String getGeminiApiUrl() {
        return geminiBaseUrl + "/" + geminiModel + ":" + geminiEndpoint;
    }
    
    public String getGeminiBaseUrl() {
        return geminiBaseUrl;
    }
    
    public String getGeminiEndpoint() {
        return geminiEndpoint;
    }
    
    public String getAiProvider() {
        return aiProvider;
    }

    public String getDefaultUserName() {return defaultUserName; }
>>>>>>> sweeger_setup
    
    public boolean isGoogleApiKeyConfigured() {
        return googleApiKey != null && !googleApiKey.trim().isEmpty();
    }
}
