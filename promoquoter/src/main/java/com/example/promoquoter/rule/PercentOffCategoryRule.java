package com.example.promoquoter.rule;

import com.example.promoquoter.domain.Cart;
import com.example.promoquoter.domain.CartItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class PercentOffCategoryRule implements PromotionRule {
    private static final Logger logger = LoggerFactory.getLogger(PercentOffCategoryRule.class);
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
        logger.info("Checking if PercentOffCategoryRule applies to product: {}", item.getProductId());
        logger.info("Product category: {}, Rule category: {}", 
                   item.getProduct().getCategory(), category);
        boolean applies = item.getProduct() != null && 
               category.equalsIgnoreCase(item.getProduct().getCategory());
        logger.info("Rule applies: {}", applies);
        return applies;
    }
    
    @Override
    public BigDecimal apply(Cart cart, CartItem item) {
        logger.info("Applying PercentOffCategoryRule to product: {}", item.getProductId());
        BigDecimal originalPrice = item.getProduct().getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()));
        
        BigDecimal discount = originalPrice
                .multiply(percentage)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        
        item.addAppliedPromotion(description);
        logger.info("Applied promotion: {}", description);
        return originalPrice.subtract(discount);
    }
    
    @Override
    public String getDescription() {
        return description;
    }
}