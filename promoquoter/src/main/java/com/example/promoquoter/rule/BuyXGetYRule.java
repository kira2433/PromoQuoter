package com.example.promoquoter.rule;

import com.example.promoquoter.domain.Cart;
import com.example.promoquoter.domain.CartItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.math.BigDecimal;
import java.util.UUID;

public class BuyXGetYRule implements PromotionRule {
    private static final Logger logger = LoggerFactory.getLogger(BuyXGetYRule.class);
    private final UUID productId;
    private final int buyX;
    private final int getY;
    private final String description;
    
    public BuyXGetYRule(UUID productId, int buyX, int getY, String promotionName) {
        this.productId = productId;
        this.buyX = buyX;
        this.getY = getY;
        this.description = promotionName + " (Buy " + buyX + " Get " + getY + " Free)";
    }
    
    @Override
    public boolean appliesTo(Cart cart, CartItem item) {
        logger.info("Checking if BuyXGetYRule applies to product: {}", item.getProductId());
        logger.info("Rule targets product: {}", productId);
        boolean applies = productId.equals(item.getProductId());
        logger.info("Rule applies: {}", applies);
        return applies;
    }
    
    @Override
    public BigDecimal apply(Cart cart, CartItem item) {
        logger.info("Applying BuyXGetYRule to product: {}", item.getProductId());
        int quantity = item.getQuantity();
        int sets = quantity / (buyX + getY);
        int remainder = quantity % (buyX + getY);
        
        BigDecimal pricePerUnit = item.getProduct().getPrice();
        BigDecimal paidUnits = BigDecimal.valueOf(sets * buyX + Math.min(remainder, buyX));
        
        item.addAppliedPromotion(description);
        logger.info("Applied promotion: {}", description);
        return pricePerUnit.multiply(paidUnits);
    }
    
    @Override
    public String getDescription() {
        return description;
    }
}