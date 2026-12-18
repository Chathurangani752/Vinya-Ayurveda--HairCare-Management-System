
package com.vinyaayurveda.backend.controller;

import com.vinyaayurveda.backend.model.RecommendationRule;
import com.vinyaayurveda.backend.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminApiController {

    private final CustomerRepository customerRepo;
    private final HairCareProfileRepository profileRepo;
    private final HairProgressRecordRepository progressRepo;
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final RecommendationRuleRepository ruleRepo;

    // Demo/academic admin key (replace with proper auth/JWT in production)
    private static final String ADMIN_TOKEN = "VINYA-ADMIN-2026";

    public AdminApiController(
            CustomerRepository customerRepo,
            HairCareProfileRepository profileRepo,
            HairProgressRecordRepository progressRepo,
            OrderRepository orderRepo,
            ProductRepository productRepo,
            RecommendationRuleRepository ruleRepo
    ) {
        this.customerRepo = customerRepo;
        this.profileRepo = profileRepo;
        this.progressRepo = progressRepo;
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.ruleRepo = ruleRepo;
    }

    private void requireAdmin(String token) {
        if (token == null || !ADMIN_TOKEN.equals(token.trim())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Admin authentication required");
        }
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        String email = (body.getOrDefault("email", "")).trim().toLowerCase();
        String password = body.getOrDefault("password", "");

        if ("admin@vinya.lk".equals(email) && "Admin@123".equals(password)) {
            return Map.of(
                "authenticated", true,
                "role", "ADMIN",
                "email", email,
                "token", ADMIN_TOKEN
            );
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid admin credentials");
    }

    @GetMapping("/stats")
    public Map<String, Object> getStats(@RequestHeader(value = "X-Admin-Token", required = false) String token) {
        requireAdmin(token);
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("customersCount", customerRepo.count());
        stats.put("profilesCount", profileRepo.count());
        stats.put("progressRecordsCount", progressRepo.count());
        stats.put("ordersCount", orderRepo.count());
        stats.put("productsCount", productRepo.count());
        stats.put("rulesCount", ruleRepo.count());
        return stats;
    }

    @GetMapping("/customers")
    public Object getCustomers(@RequestHeader(value = "X-Admin-Token", required = false) String token) {
        requireAdmin(token);
        return customerRepo.findAll();
    }

    @GetMapping("/rules")
    public List<RecommendationRule> getRules() {
        return ruleRepo.findAll();
    }

    @PostMapping("/rules")
    public RecommendationRule createRule(
            @RequestHeader(value = "X-Admin-Token", required = false) String token,
            @RequestBody RecommendationRule rule
            
    ) {
        requireAdmin(token);
        rule.setId(null);
        return ruleRepo.save(rule);
    }

    @PutMapping("/rules/{id}")
    public RecommendationRule updateRule(
            @RequestHeader(value = "X-Admin-Token", required = false) String token,
            @PathVariable Long id,
            @RequestBody RecommendationRule input
    ) {
        requireAdmin(token);
        RecommendationRule existing = ruleRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rule not found"));
        existing.setRuleName(input.getRuleName());
        existing.setScalpCondition(input.getScalpCondition());
        existing.setHairConcern(input.getHairConcern());
        existing.setRecommendedRoutine(input.getRecommendedRoutine());
        existing.setRecommendedProduct(input.getRecommendedProduct());
        existing.setExplanation(input.getExplanation());
        existing.setProfessionalCareRequired(input.getProfessionalCareRequired());
        existing.setActive(input.getActive());
        return ruleRepo.save(existing);
    }

    @DeleteMapping("/rules/{id}")
    public void deleteRule(
            @RequestHeader(value = "X-Admin-Token", required = false) String token,
            @PathVariable Long id
    ) {
        requireAdmin(token);
        ruleRepo.deleteById(id);
    }
}