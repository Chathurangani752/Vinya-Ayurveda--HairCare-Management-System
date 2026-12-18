package com.vinyaayurveda.backend.repository;

import com.vinyaayurveda.backend.model.HairCareProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface HairCareProfileRepository extends JpaRepository<HairCareProfile, Long> {
    Optional<HairCareProfile> findByCustomerEmail(String customerEmail);
}
