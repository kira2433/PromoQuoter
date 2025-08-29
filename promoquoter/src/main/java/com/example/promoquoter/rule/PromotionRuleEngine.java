package com.example.promoquoter.rule;

import com.example.promoquoter.domain.Cart;
import com.example.promoquoter.domain.CartItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class PromotionRuleEngine {
    private static final Logger logger = LoggerFactory.getLogger(PromotionRuleEngine.class);
    private final List<PromotionRule> rules;
    
    public PromotionRuleEngine(List<PromotionRule> rules) {
        this.rules = rules;
        logger.info("Loaded {} promotion rules", rules.size());
        for (int i = 0; i < rules.size(); i++) {
            logger.info("Rule {}: {}", i + 1, rules.get(i).getDescription());
        }
    }
    
    public void applyRules(Cart cart) {
        logger.info("Applying rules to cart with {} items", cart.getItems().size());
        
        for (CartItem item : cart.getItems()) {
            logger.info("Processing item: {} (quantity: {})", 
                       item.getProductId(), item.getQuantity());
            
            if (item.getProduct() == null) {
                logger.error("Product not set for item: {}", item.getProductId());
                continue;
            }
            
            logger.info("Product details: {} (Category: {})", 
                       item.getProduct().getName(), item.getProduct().getCategory());
            
            BigDecimal originalPrice = item.getProduct().getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));
            
            item.setOriginalPrice(originalPrice);
            BigDecimal finalPrice = originalPrice;
            
            logger.info("Original price: {}", originalPrice);
            
            boolean anyRuleApplied = false;
            for (PromotionRule rule : rules) {
                logger.info("Checking rule: {}", rule.getDescription());
                if (rule.appliesTo(cart, item)) {
                    logger.info("Rule applies: {}", rule.getDescription());
                    finalPrice = rule.apply(cart, item);
                    anyRuleApplied = true;
                    logger.info("Price after rule: {}", finalPrice);
                } else {
                    logger.info("Rule does not apply: {}", rule.getDescription());
                }
            }
            
            if (!anyRuleApplied) {
                logger.info("No rules applied to this item");
            }
            
            if (finalPrice.compareTo(BigDecimal.ZERO) < 0) {
                finalPrice = BigDecimal.ZERO;
            }
            
            item.setFinalPrice(finalPrice);
            logger.info("Final price for item: {}", finalPrice);
        }
    }
}