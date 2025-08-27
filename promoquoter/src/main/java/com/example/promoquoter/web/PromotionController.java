package com.example.promoquoter.web;

import com.example.promoquoter.domain.Promotion;
import com.example.promoquoter.repository.PromotionRepository;
import com.example.promoquoter.web.dto.PromotionRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
class PromotionController {
    private final PromotionRepository promotionRepository;
    
    public PromotionController(PromotionRepository promotionRepository) {
        this.promotionRepository = promotionRepository;
    }
    
    @PostMapping("/promotions")
    public ResponseEntity<Promotion> createPromotion(@Valid @RequestBody PromotionRequest request) {
        Promotion promotion = new Promotion(
            request.getName(),
            request.getType(),
            request.getParameters(),
            request.getPriority()
        );
        promotion.setActive(request.isActive());
        
        Promotion savedPromotion = promotionRepository.save(promotion);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPromotion);
    }
    
    @GetMapping("/promotions")
    public List<Promotion> getAllPromotions() {
        return promotionRepository.findAll();
    }
}