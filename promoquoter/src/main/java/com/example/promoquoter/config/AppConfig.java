package com.example.promoquoter.config;

import com.example.promoquoter.domain.Promotion;
import com.example.promoquoter.repository.PromotionRepository;
import com.example.promoquoter.rule.PromotionRule;
import com.example.promoquoter.rule.PromotionRuleFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class AppConfig {
    private static final Logger logger = LoggerFactory.getLogger(AppConfig.class);
    
    @Bean
    public List<PromotionRule> promotionRules(PromotionRepository promotionRepository) {
        try {
            // Get all active promotions ordered by priority
            List<Promotion> activePromotions = promotionRepository.findByActiveTrueOrderByPriorityAsc();
            logger.info("Found {} active promotions in database", activePromotions.size());
            
            // Log each promotion for debugging
            for (Promotion promotion : activePromotions) {
                logger.info("Promotion: {} (Type: {}, Priority: {})", 
                           promotion.getName(), promotion.getType(), promotion.getPriority());
                logger.info("Parameters: {}", promotion.getParameters());
            }
            
            // Create rules from promotions
            List<PromotionRule> rules = activePromotions.stream()
                    .map(promotion -> {
                        try {
                            PromotionRule rule = PromotionRuleFactory.createRule(promotion);
                            logger.info("Successfully created rule: {}", rule.getDescription());
                            return rule;
                        } catch (Exception e) {
                            logger.error("Failed to create rule from promotion: {}", promotion.getName(), e);
                            return null;
                        }
                    })
                    .filter(rule -> rule != null) // Filter out null rules
                    .collect(Collectors.toList());
            
            logger.info("Successfully created {} promotion rules", rules.size());
            return rules;
            
        } catch (Exception e) {
            logger.error("Error loading promotion rules", e);
            return List.of(); // Return empty list instead of crashing
        }
    }
}