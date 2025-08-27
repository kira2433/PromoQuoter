package com.example.promoquoter.rule;

import com.example.promoquoter.domain.Cart;
import com.example.promoquoter.domain.CartItem;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class PercentOffCategoryRule implements PromotionRule {
    private final String category;
    private final BigDecimal percentage;
    private final String description;
    
    public PercentOffCategoryRule(String category, BigDecimal percentage, String promotionName) {
        this.category = category;
        this.percentage = percentage;
        this.description = promotionName + " (" + percentage + "% off " + category + ")";
    }
    
    @Override
    public boolean appliesTo(Cart cart, CartItem item) {
        return item.getProduct() != null && 
               category.equalsIgnoreCase(item.getProduct().getCategory());
    }
    
    @Override
    public BigDecimal apply(Cart cart, CartItem item) {
        BigDecimal originalPrice = item.getProduct().getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()));
        
        BigDecimal discount = originalPrice
                .multiply(percentage)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        
        item.addAppliedPromotion(description);
        return originalPrice.subtract(discount);
    }
    
    @Override
    public String getDescription() {
        return description;
    }
}