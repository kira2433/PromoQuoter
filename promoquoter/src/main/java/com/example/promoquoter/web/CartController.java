package com.example.promoquoter.web;

import com.example.promoquoter.domain.*;
import com.example.promoquoter.repository.ProductRepository;
import com.example.promoquoter.service.CartService;
import com.example.promoquoter.service.IdempotencyService;
import com.example.promoquoter.service.InventoryService;
import com.example.promoquoter.web.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cart")
class CartController {
    private final CartService cartService;
    private final InventoryService inventoryService;
    private final IdempotencyService idempotencyService;
    private final ProductRepository productRepository;
    
    public CartController(CartService cartService, InventoryService inventoryService,
                         IdempotencyService idempotencyService, ProductRepository productRepository) {
        this.cartService = cartService;
        this.inventoryService = inventoryService;
        this.idempotencyService = idempotencyService;
        this.productRepository = productRepository;
    }
   
    
    @PostMapping("/quote")
    public CartResponse quoteCart(@Valid @RequestBody CartRequest request) {
        Cart cart = new Cart(
            request.getItems().stream()
                .map(item -> new CartItem(item.getProductId(), item.getQuantity()))
                .collect(Collectors.toList()),
            request.getCustomerSegment()
        );
        
        Cart calculatedCart = cartService.calculateCart(cart);
        BigDecimal total = cartService.calculateTotal(calculatedCart);
        List<String> promotions = cartService.getAppliedPromotions(calculatedCart);
        
        CartResponse response = new CartResponse();
        response.setItems(calculatedCart.getItems().stream()
            .map(this::convertToItemResponse)
            .collect(Collectors.toList()));
        response.setTotalPrice(total);
        response.setAppliedPromotions(promotions);
        
        return response;
    }
    
    @PostMapping("/confirm")
    public ResponseEntity<?> confirmCart(
            @Valid @RequestBody CartRequest request,
            @RequestHeader(value = "Idempotency-Key", required = false) String idempotencyKey) {
        
        if (idempotencyKey != null) {
            var existingOrder = idempotencyService.findOrderByKey(idempotencyKey);
            if (existingOrder.isPresent()) {
                OrderResponse response = new OrderResponse();
                response.setOrderId(existingOrder.get().getId());
                response.setTotalPrice(existingOrder.get().getTotalPrice());
                response.setStatus(existingOrder.get().getStatus().toString());
                return ResponseEntity.ok(response);
            }
        }
        
        Cart cart = new Cart(
            request.getItems().stream()
                .map(item -> new CartItem(item.getProductId(), item.getQuantity()))
                .collect(Collectors.toList()),
            request.getCustomerSegment()
        );
        
        try {
            inventoryService.validateStock(cart);
            
            Cart calculatedCart = cartService.calculateCart(cart);
            BigDecimal total = cartService.calculateTotal(calculatedCart);
            
            inventoryService.reserveInventory(cart);
            
            List<OrderItem> orderItems = calculatedCart.getItems().stream()
                .map(item -> {
                    Product product = productRepository.findById(item.getProductId()).orElseThrow();
                    return new OrderItem(
                        item.getProductId(),
                        product.getName(),
                        item.getQuantity(),
                        product.getPrice(),
                        item.getFinalPrice()
                    );
                })
                .collect(Collectors.toList());
            
            Order order = new Order(orderItems, total, idempotencyKey);
            idempotencyService.saveOrderWithKey(order, idempotencyKey);
            
            OrderResponse response = new OrderResponse();
            response.setOrderId(order.getId());
            response.setTotalPrice(order.getTotalPrice());
            response.setStatus(order.getStatus().toString());
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (RuntimeException e) {
            if (e.getMessage().contains("Insufficient stock")) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Insufficient stock: " + e.getMessage());
            }
            throw e;
        }
    }
    
    private CartItemResponse convertToItemResponse(CartItem item) {
        CartItemResponse response = new CartItemResponse();
        response.setProductId(item.getProductId());
        response.setProductName(item.getProduct().getName());
        response.setQuantity(item.getQuantity());
        response.setUnitPrice(item.getProduct().getPrice());
        response.setOriginalPrice(item.getOriginalPrice());
        response.setFinalPrice(item.getFinalPrice());
        response.setAppliedPromotions(item.getAppliedPromotions());
        return response;
    }
}

