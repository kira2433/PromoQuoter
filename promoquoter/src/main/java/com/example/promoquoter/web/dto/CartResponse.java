package com.example.promoquoter.web.dto;

import java.math.BigDecimal;
import java.util.List;

public class CartResponse {
    private List<CartItemResponse> items;
    private BigDecimal totalPrice;
    private List<String> appliedPromotions;
    
    public List<CartItemResponse> getItems() { return items; }
    public void setItems(List<CartItemResponse> items) { this.items = items; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public List<String> getAppliedPromotions() { return appliedPromotions; }
    public void setAppliedPromotions(List<String> appliedPromotions) { this.appliedPromotions = appliedPromotions; }
}