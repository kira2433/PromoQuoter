package com.example.promoquoter.rule;

import com.example.promoquoter.domain.Promotion;
import java.math.BigDecimal;
import java.util.UUID;

public class PromotionRuleFactory {
    public static PromotionRule createRule(Promotion promotion) {
        String type = promotion.getType();
        var params = promotion.getParameters();
        
        switch (type) {
            case "PERCENT_OFF_CATEGORY":
                String category = params.get("category");
                BigDecimal percentage = new BigDecimal(params.get("percentage"));
                return new PercentOffCategoryRule(category, percentage, promotion.getName());
                
            case "BUY_X_GET_Y":
                UUID productId = UUID.fromString(params.get("productId"));
                int buyX = Integer.parseInt(params.get("buyX"));
                int getY = Integer.parseInt(params.get("getY"));
                return new BuyXGetYRule(productId, buyX, getY, promotion.getName());
                
            default:
                throw new IllegalArgumentException("Unknown promotion type: " + type);
        }
    }
}