package com.vinya.haircare.repository;

import com.vinya.haircare.model.HairProgressRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface HairProgressRepository extends JpaRepository<HairProgressRecord, Long> {
    List<HairProgressRecord> findByCustomerEmailOrderByRecordDateDesc(String customerEmail);
    Optional<HairProgressRecord> findByIdAndCustomerEmail(Long id, String customerEmail);
}
