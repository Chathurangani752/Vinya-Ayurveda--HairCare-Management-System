package com.vinyaayurveda.backend.repository;

import com.vinyaayurveda.backend.model.RecommendationRule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecommendationRuleRepository extends JpaRepository<RecommendationRule, Long> {
    List<RecommendationRule> findByActiveTrue();
}