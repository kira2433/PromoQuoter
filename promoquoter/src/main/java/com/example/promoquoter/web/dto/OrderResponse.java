package com.example.promoquoter.web.dto;

import java.math.BigDecimal;
import java.util.UUID;

public class OrderResponse {
    private UUID orderId;
    private BigDecimal totalPrice;
    private String status;
    
    public UUID getOrderId() { return orderId; }
    public void setOrderId(UUID orderId) { this.orderId = orderId; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}