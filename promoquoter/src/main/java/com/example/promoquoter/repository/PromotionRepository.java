// PromotionRepository.java
package com.example.promoquoter.repository;

import com.example.promoquoter.domain.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, UUID> {
    List<Promotion> findByActiveTrueOrderByPriorityAsc();
}