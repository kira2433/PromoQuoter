package com.example.promoquoter.config;

import com.example.promoquoter.domain.Promotion;
import com.example.promoquoter.domain.Product;
import com.example.promoquoter.repository.PromotionRepository;
import com.example.promoquoter.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import java.util.List;

@Configuration
public class DataInitializer {
    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    
    @Bean
    CommandLineRunner initDatabase(ProductRepository productRepository, PromotionRepository promotionRepository) {
        return args -> {
            // Check if data already exists
            if (productRepository.count() == 0 && promotionRepository.count() == 0) {
                logger.info("Initializing database with sample data...");
                
                // Create products
                Product laptop = new Product("Laptop", "ELECTRONICS", new BigDecimal("999.99"), 10);
                laptop.setId(UUID.fromString("550e8400-e29b-41d4-a716-446655440000"));
                
                Product tshirt = new Product("T-Shirt", "CLOTHING", new BigDecimal("19.99"), 50);
                tshirt.setId(UUID.fromString("550e8400-e29b-41d4-a716-446655440001"));
                
                Product coffeeMug = new Product("Coffee Mug", "HOME", new BigDecimal("9.99"), 30);
                coffeeMug.setId(UUID.fromString("550e8400-e29b-41d4-a716-446655440002"));
                
                Product smartphone = new Product("Smartphone", "ELECTRONICS", new BigDecimal("699.99"), 15);
                smartphone.setId(UUID.fromString("550e8400-e29b-41d4-a716-446655440003"));
                
                productRepository.saveAll(List.of(laptop, tshirt, coffeeMug, smartphone));
                
                // Create promotions
                Promotion electronicsPromo = new Promotion();
                electronicsPromo.setId(UUID.fromString("660e8400-e29b-41d4-a716-446655440000"));
                electronicsPromo.setName("10% Off Electronics");
                electronicsPromo.setType("PERCENT_OFF_CATEGORY");
                electronicsPromo.setParameters(Map.of("category", "ELECTRONICS", "percentage", "10"));
                electronicsPromo.setPriority(1);
                electronicsPromo.setActive(true);
                
                Promotion tshirtPromo = new Promotion();
                tshirtPromo.setId(UUID.fromString("660e8400-e29b-41d4-a716-446655440001"));
                tshirtPromo.setName("Buy 2 Get 1 Free T-Shirts");
                tshirtPromo.setType("BUY_X_GET_Y");
                tshirtPromo.setParameters(Map.of(
                    "productId", "550e8400-e29b-41d4-a716-446655440001",
                    "buyX", "2",
                    "getY", "1"
                ));
                tshirtPromo.setPriority(2);
                tshirtPromo.setActive(true);
                
                promotionRepository.saveAll(List.of(electronicsPromo, tshirtPromo));
                
                logger.info("Database initialized with sample data");
            } else {
                logger.info("Database already contains data, skipping initialization");
            }
        };
    }
}