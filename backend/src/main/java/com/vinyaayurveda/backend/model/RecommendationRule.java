package com.vinyaayurveda.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "recommendation_rules")
public class RecommendationRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rule_name", nullable = false)
    private String ruleName;

    @Column(name = "scalp_condition", nullable = false)
    private String scalpCondition;

    @Column(name = "hair_concern", nullable = false)
    private String hairConcern;

    @Column(name = "recommended_routine", nullable = false)
    private String recommendedRoutine;

    @Column(name = "recommended_product", nullable = false)
    private String recommendedProduct;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String explanation;

    @Column(name = "professional_care_required")
    private Boolean professionalCareRequired = false;

    private Boolean active = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRuleName() { return ruleName; }
    public void setRuleName(String ruleName) { this.ruleName = ruleName; }

    public String getScalpCondition() { return scalpCondition; }
    public void setScalpCondition(String scalpCondition) { this.scalpCondition = scalpCondition; }

    public String getHairConcern() { return hairConcern; }
    public void setHairConcern(String hairConcern) { this.hairConcern = hairConcern; }

    public String getRecommendedRoutine() { return recommendedRoutine; }
    public void setRecommendedRoutine(String recommendedRoutine) { this.recommendedRoutine = recommendedRoutine; }

    public String getRecommendedProduct() { return recommendedProduct; }
    public void setRecommendedProduct(String recommendedProduct) { this.recommendedProduct = recommendedProduct; }

    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }

    public Boolean getProfessionalCareRequired() { return professionalCareRequired; }
    public void setProfessionalCareRequired(Boolean professionalCareRequired) { this.professionalCareRequired = professionalCareRequired; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}