package com.example.promoquoter.rule;

import com.example.promoquoter.domain.Cart;
import com.example.promoquoter.domain.CartItem;
import java.math.BigDecimal;

public interface PromotionRule {
    boolean appliesTo(Cart cart, CartItem item);
    BigDecimal apply(Cart cart, CartItem item);
    String getDescription();
}