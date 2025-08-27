package com.example.promoquoter.web.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class CartRequest {
    @NotNull
    private List<CartItemRequest> items;
    
    private String customerSegment = "REGULAR";
    
    public List<CartItemRequest> getItems() { return items; }
    public void setItems(List<CartItemRequest> items) { this.items = items; }
    public String getCustomerSegment() { return customerSegment; }
    public void setCustomerSegment(String customerSegment) { this.customerSegment = customerSegment; }
}