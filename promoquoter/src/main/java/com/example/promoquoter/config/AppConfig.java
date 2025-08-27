package com.example.promoquoter.config;

import com.example.promoquoter.domain.Promotion;
import com.example.promoquoter.repository.PromotionRepository;
import com.example.promoquoter.rule.PromotionRule;
import com.example.promoquoter.rule.PromotionRuleFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class AppConfig {
    @Bean
    public List<PromotionRule> promotionRules(PromotionRepository promotionRepository) {
        List<Promotion> activePromotions = promotionRepository.findByActiveTrueOrderByPriorityAsc();
        return activePromotions.stream()
                .map(PromotionRuleFactory::createRule)
                .collect(Collectors.toList());
    }
}