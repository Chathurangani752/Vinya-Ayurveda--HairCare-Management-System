package com.vinyaayurveda.backend.repository;

import com.vinyaayurveda.backend.model.HairProgressRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface HairProgressRecordRepository extends JpaRepository<HairProgressRecord, Long> {
    List<HairProgressRecord> findByCustomerEmailOrderByRecordDateDesc(String customerEmail);
    Optional<HairProgressRecord> findByIdAndCustomerEmail(Long id, String customerEmail);
}
