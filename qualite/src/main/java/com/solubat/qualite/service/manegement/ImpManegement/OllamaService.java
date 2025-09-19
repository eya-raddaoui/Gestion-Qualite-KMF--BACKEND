package com.solubat.qualite.service.manegement.ImpManegement;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.solubat.qualite.dto.externe.OllamaChatRequest;
import com.solubat.qualite.dto.externe.OllamaChatResponse;

import org.springframework.http.*;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.util.*;
import java.util.stream.Collectors;

@Service
public class OllamaService {
    
    private static final Logger logger = LoggerFactory.getLogger(OllamaService.class);
    private static final String OLLAMA_BASE_URL = "http://localhost:11434";
    
    private final RestTemplate restTemplate;
    
    public OllamaService() {
        this.restTemplate = new RestTemplate();
        
        // Configure timeout settings
        HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
        factory.setConnectTimeout(10000);
        factory.setReadTimeout(60000);
        this.restTemplate.setRequestFactory(factory);
    }
    
    public boolean isOllamaHealthy() {
        try {
            ResponseEntity<String> response = restTemplate.getForEntity(
                OLLAMA_BASE_URL + "/api/version", String.class);
            return response.getStatusCode().is2xxSuccessful();
        } catch (Exception e) {
            logger.error("Ollama health check failed: {}", e.getMessage());
            return false;
        }
    }
    
    public List<String> getAvailableModels() {
        try {
            ResponseEntity<Map> response = restTemplate.getForEntity(
                OLLAMA_BASE_URL + "/api/tags", Map.class);
            
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                List<Map<String, Object>> models = (List<Map<String, Object>>) response.getBody().get("models");
                if (models != null) {
                    return models.stream()
                        .map(model -> (String) model.get("name"))
                        .collect(Collectors.toList());
                }
            }
        } catch (Exception e) {
            logger.error("Failed to get available models: {}", e.getMessage());
        }
        return Collections.emptyList();
    }
    
    public String generateResponse(String model, String prompt) {
        try {
            OllamaChatRequest request = new OllamaChatRequest(model, prompt);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<OllamaChatRequest> entity = new HttpEntity<>(request, headers);
            
            ResponseEntity<OllamaChatResponse> response = restTemplate.postForEntity(
                OLLAMA_BASE_URL + "/api/generate", entity, OllamaChatResponse.class);
            
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                OllamaChatResponse chatResponse = response.getBody();
                if (chatResponse.getError() != null) {
                    throw new RuntimeException("Ollama error: " + chatResponse.getError());
                }
                return chatResponse.getResponse();
            } else {
                throw new RuntimeException("Failed to get response from Ollama");
            }
            
        } catch (Exception e) {
            logger.error("Error generating response: {}", e.getMessage());
            throw new RuntimeException("Failed to generate response: " + e.getMessage());
        }
    }
    
    public String enhancePromptForAssistant(String userMessage) {
        return """
            You are a helpful AI coding assistant. You should:
            - Provide clear, concise, and accurate responses
            - When helping with code, explain your reasoning
            - Be friendly and professional
            - If you're unsure about something, acknowledge it
            - Format your responses in a readable way
            
            User question: %s
            """.formatted(userMessage);
    }
}