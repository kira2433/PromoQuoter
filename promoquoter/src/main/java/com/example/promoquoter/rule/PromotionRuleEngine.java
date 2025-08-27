package com.example.promoquoter.rule;

import com.example.promoquoter.domain.Cart;
import com.example.promoquoter.domain.CartItem;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class PromotionRuleEngine {
    private final List<PromotionRule> rules;
    
    public PromotionRuleEngine(List<PromotionRule> rules) {
        this.rules = rules;
    }
    
    public void applyRules(Cart cart) {
        for (CartItem item : cart.getItems()) {
            BigDecimal originalPrice = item.getProduct().getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));
            
            item.setOriginalPrice(originalPrice);
            BigDecimal finalPrice = originalPrice;
            
            for (PromotionRule rule : rules) {
                if (rule.appliesTo(cart, item)) {
                    finalPrice = rule.apply(cart, item);
                }
            }
            
            if (finalPrice.compareTo(BigDecimal.ZERO) < 0) {
                finalPrice = BigDecimal.ZERO;
            }
            
            item.setFinalPrice(finalPrice);
        }
    }
}