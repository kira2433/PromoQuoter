package com.example.promoquoter.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "promotions")
public class Promotion {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @NotBlank
    private String name;
    
    @NotBlank
    private String type;
    
    @ElementCollection
    @CollectionTable(name = "promotion_parameters", 
                    joinColumns = @JoinColumn(name = "promotion_id"))
    @MapKeyColumn(name = "param_key")
    @Column(name = "param_value")
    private Map<String, String> parameters;
    
    @Min(0)
    private int priority;
    
    private boolean active = true;
    
    public Promotion() {}
    
    public Promotion(String name, String type, Map<String, String> parameters, int priority) {
        this.name = name;
        this.type = type;
        this.parameters = parameters;
        this.priority = priority;
    }
    
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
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