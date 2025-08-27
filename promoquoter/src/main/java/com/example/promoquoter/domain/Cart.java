// Cart.java and CartItem.java (value objects, not entities)
package com.example.promoquoter.domain;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class Cart {
    @NotNull
    private List<CartItem> items;
    
    private String customerSegment; // REGULAR, PREMIUM, etc.
    
    // Constructors, getters, and setters
    public Cart() {}
    
    public Cart(List<CartItem> items, String customerSegment) {
        this.items = items;
        this.customerSegment = customerSegment;
    }
    
    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }
    public String getCustomerSegment() { return customerSegment; }
    public void setCustomerSegment(String customerSegment) { this.customerSegment = customerSegment; }
}

