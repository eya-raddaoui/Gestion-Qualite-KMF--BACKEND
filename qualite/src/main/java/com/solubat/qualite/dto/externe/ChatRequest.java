package com.solubat.qualite.dto.externe;

public class ChatRequest {
	 private String message;
	    private String model = "mistral";
	    
	    // Constructors
	    public ChatRequest() {}
	    
	    public ChatRequest(String message, String model) {
	        this.message = message;
	        this.model = model;
	    }
	    
	    // Getters and Setters
	    public String getMessage() { return message; }
	    public void setMessage(String message) { this.message = message; }
	    
	    public String getModel() { return model; }
	    public void setModel(String model) { this.model = model; }
	}

