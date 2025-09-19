package com.solubat.qualite.web.message.donneDeBase.Mangement;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.dto.externe.ChatRequest;
import com.solubat.qualite.dto.externe.ChatResponse;
import com.solubat.qualite.service.manegement.ImpManegement.OllamaService;

import org.springframework.http.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/ollama")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:3000"})
public class OllamaController {
    
    private static final Logger logger = LoggerFactory.getLogger(OllamaController.class);
    
    private final OllamaService ollamaService;
    
    public OllamaController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> response = new HashMap();
        boolean isHealthy = ollamaService.isOllamaHealthy();
        
        response.put("status", isHealthy ? "UP" : "DOWN");
        response.put("ollama_available", isHealthy);
        response.put("timestamp", System.currentTimeMillis());
        
        if (isHealthy) {
            List<String> models = ollamaService.getAvailableModels();
            response.put("available_models", models);
            response.put("mistral_available", models.stream()
                .anyMatch(model -> model.toLowerCase().contains("mistral")));
        }
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/models")
    public ResponseEntity<List<String>> getModels() {
        try {
            List<String> models = ollamaService.getAvailableModels();
            return ResponseEntity.ok(models);
        } catch (Exception e) {
            logger.error("Error getting models: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Collections.emptyList());
        }
    }
    
    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        try {
            logger.info("Received chat request for model: {}, message: {}", 
                request.getModel(), request.getMessage());
            
            if (request.getMessage() == null || request.getMessage().trim().isEmpty()) {
                ChatResponse errorResponse = new ChatResponse();
                errorResponse.setSuccess(false);
                errorResponse.setError("Message cannot be empty");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            // Check if Ollama is available
            if (!ollamaService.isOllamaHealthy()) {
                ChatResponse errorResponse = new ChatResponse();
                errorResponse.setSuccess(false);
                errorResponse.setError("Ollama server is not available. Please ensure Ollama is running.");
                return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(errorResponse);
            }
            
            // Enhance the prompt for better assistant responses
            String enhancedPrompt = ollamaService.enhancePromptForAssistant(request.getMessage());
            
            // Generate response using Ollama
            String response = ollamaService.generateResponse(request.getModel(), enhancedPrompt);
            
            ChatResponse chatResponse = new ChatResponse();
            chatResponse.setResponse(response);
            chatResponse.setModel(request.getModel());
            chatResponse.setSuccess(true);
            
            logger.info("Successfully generated response for user message");
            return ResponseEntity.ok(chatResponse);
            
        } catch (Exception e) {
            logger.error("Error processing chat request: {}", e.getMessage(), e);
            
            ChatResponse errorResponse = new ChatResponse();
            errorResponse.setSuccess(false);
            errorResponse.setError("Failed to process your request: " + e.getMessage());
            errorResponse.setModel(request.getModel());
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}