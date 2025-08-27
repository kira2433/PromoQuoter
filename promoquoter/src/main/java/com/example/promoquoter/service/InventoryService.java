// InventoryService.java
package com.example.promoquoter.service;

import com.example.promoquoter.domain.Cart;
import com.example.promoquoter.domain.CartItem;
import com.example.promoquoter.domain.Product;
import com.example.promoquoter.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {
    private final ProductRepository productRepository;
    
    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    @Transactional
    public void reserveInventory(Cart cart) {
        for (CartItem item : cart.getItems()) {
            Product product = productRepository.findByIdForUpdate(item.getProductId());
            
            if (product.getStock() < item.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }
            
            product.setStock(product.getStock() - item.getQuantity());
            productRepository.save(product);
        }
    }
    
    @Transactional(readOnly = true)
    public void validateStock(Cart cart) {
        for (CartItem item : cart.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + item.getProductId()));
            
            if (product.getStock() < item.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }
        }
    }
}