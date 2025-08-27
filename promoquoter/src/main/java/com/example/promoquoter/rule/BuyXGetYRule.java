// BuyXGetYRule.java
package com.example.promoquoter.rule;

import com.example.promoquoter.domain.Cart;
import com.example.promoquoter.domain.CartItem;
import java.math.BigDecimal;
import java.util.UUID;

public class BuyXGetYRule implements PromotionRule {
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
        return productId.equals(item.getProductId());
    }
    
    @Override
    public BigDecimal apply(Cart cart, CartItem item) {
        int quantity = item.getQuantity();
        int sets = quantity / (buyX + getY);
        int remainder = quantity % (buyX + getY);
        
        BigDecimal pricePerUnit = item.getProduct().getPrice();
        BigDecimal paidUnits = BigDecimal.valueOf(sets * buyX + Math.min(remainder, buyX));
        
        item.addAppliedPromotion(description);
        return pricePerUnit.multiply(paidUnits);
    }
    
    @Override
    public String getDescription() {
        return description;
    }
}