package com.solubat.qualite.dto.externe;

public class ChatResponse {
	 private String response;
	    private String model;
	    private boolean success;
	    private String error;
	    
	    // Constructors
	    public ChatResponse() {}
	    
	    public ChatResponse(String response, String model, boolean success) {
	        this.response = response;
	        this.model = model;
	        this.success = success;
	    }
	    
	    // Getters and Setters
	    public String getResponse() { return response; }
	    public void setResponse(String response) { this.response = response; }
	    
	    public String getModel() { return model; }
	    public void setModel(String model) { this.model = model; }
	    
	    public boolean isSuccess() { return success; }
	    public void setSuccess(boolean success) { this.success = success; }
	    
	    public String getError() { return error; }
	    public void setError(String error) { this.error = error; }
	}


