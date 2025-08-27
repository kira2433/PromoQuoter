package com.example.promoquoter.domain;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CartItem {
    @NotNull
    private UUID productId;
    
    private int quantity;
    
    private transient Product product;
    private transient BigDecimal originalPrice;
    private transient BigDecimal finalPrice;
    private transient List<String> appliedPromotions;
    
    public CartItem() {}
    
    public CartItem(UUID productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
        this.appliedPromotions = new ArrayList<>();
    }
    
    public UUID getProductId() { return productId; }
    public void setProductId(UUID productId) { this.productId = productId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public BigDecimal getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(BigDecimal originalPrice) { this.originalPrice = originalPrice; }
    public BigDecimal getFinalPrice() { return finalPrice; }
    public void setFinalPrice(BigDecimal finalPrice) { this.finalPrice = finalPrice; }
    public List<String> getAppliedPromotions() { return appliedPromotions; }
    public void setAppliedPromotions(List<String> appliedPromotions) { this.appliedPromotions = appliedPromotions; }
    
    public void addAppliedPromotion(String promotion) {
        this.appliedPromotions.add(promotion);
    }
}