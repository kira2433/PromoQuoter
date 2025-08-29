package com.example.promoquoter.rule;

import com.example.promoquoter.domain.Promotion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

public class PromotionRuleFactory {
    private static final Logger logger = LoggerFactory.getLogger(PromotionRuleFactory.class);
    
    public static PromotionRule createRule(Promotion promotion) {
        String type = promotion.getType();
        Map<String, String> params = promotion.getParameters();
        
        logger.info("Creating rule from promotion: {}", promotion.getName());
        logger.info("Type: {}, Parameters: {}", type, params);
        
        try {
            switch (type) {
                case "PERCENT_OFF_CATEGORY":
                    String category = params.get("category");
                    String percentageStr = params.get("percentage");
                    if (category == null || percentageStr == null) {
                        throw new IllegalArgumentException("Missing required parameters for PERCENT_OFF_CATEGORY rule");
                    }
                    BigDecimal percentage = new BigDecimal(percentageStr);
                    return new PercentOffCategoryRule(category, percentage, promotion.getName());
                    
                case "BUY_X_GET_Y":
                    String productIdStr = params.get("productId");
                    String buyXStr = params.get("buyX");
                    String getYStr = params.get("getY");
                    if (productIdStr == null || buyXStr == null || getYStr == null) {
                        throw new IllegalArgumentException("Missing required parameters for BUY_X_GET_Y rule");
                    }
                    UUID productId = UUID.fromString(productIdStr);
                    int buyX = Integer.parseInt(buyXStr);
                    int getY = Integer.parseInt(getYStr);
                    return new BuyXGetYRule(productId, buyX, getY, promotion.getName());
                    
                default:
                    throw new IllegalArgumentException("Unknown promotion type: " + type);
            }
        } catch (Exception e) {
            logger.error("Error creating rule from promotion: {}", promotion.getName(), e);
            throw new RuntimeException("Failed to create rule from promotion: " + promotion.getName(), e);
        }
    }
}