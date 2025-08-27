package com.example.promoquoter.web.dto;

import jakarta.validation.constraints.*;
import java.util.Map;

public class PromotionRequest {
    @NotBlank
    private String name;
    
    @NotBlank
    private String type;
    
    private Map<String, String> parameters;
    
    @Min(0)
    private int priority;
    
    private boolean active = true;
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Map<String, String> getParameters() { return parameters; }
    public void setParameters(Map<String, String> parameters) { this.parameters = parameters; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}