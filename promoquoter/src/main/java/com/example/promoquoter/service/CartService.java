package com.example.promoquoter.service;

import com.example.promoquoter.domain.Cart;
import com.example.promoquoter.domain.CartItem;
import com.example.promoquoter.domain.Product;
import com.example.promoquoter.repository.ProductRepository;
import com.example.promoquoter.rule.PromotionRuleEngine;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class CartService {
    private final ProductRepository productRepository;
    private final PromotionRuleEngine ruleEngine;
    
    public CartService(ProductRepository productRepository, PromotionRuleEngine ruleEngine) {
        this.productRepository = productRepository;
        this.ruleEngine = ruleEngine;
    }
    
    @Transactional(readOnly = true)
    public Cart calculateCart(Cart cart) {
        for (CartItem item : cart.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + item.getProductId()));
            item.setProduct(product);
        }
        
        ruleEngine.applyRules(cart);
        
        return cart;
    }
    
    public BigDecimal calculateTotal(Cart cart) {
        return cart.getItems().stream()
                .map(CartItem::getFinalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    public List<String> getAppliedPromotions(Cart cart) {
        List<String> promotions = new ArrayList<>();
        for (CartItem item : cart.getItems()) {
            promotions.addAll(item.getAppliedPromotions());
        }
        return promotions;
    }
}