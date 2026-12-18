package com.vinyaayurveda.backend.service;

import com.vinyaayurveda.backend.model.HairCareProfile;
import com.vinyaayurveda.backend.model.HairProgressRecord;
import com.vinyaayurveda.backend.repository.HairCareProfileRepository;
import com.vinyaayurveda.backend.repository.HairProgressRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class HairCareService {
    private final HairCareProfileRepository profiles;
    private final HairProgressRecordRepository progress;

    public HairCareService(HairCareProfileRepository profiles, HairProgressRecordRepository progress) {
        this.profiles = profiles;
        this.progress = progress;
    }

    public HairCareProfile getProfile(String email) {
        return profiles.findByCustomerEmail(email).orElseGet(() -> {
            HairCareProfile p = new HairCareProfile();
            p.setCustomerEmail(email);
            p.setDisplayName(email.contains("@") ? email.substring(0, email.indexOf('@')) : email);
            return p;
        });
    }

    @Transactional
    public HairCareProfile saveProfile(String email, HairCareProfile input) {
        HairCareProfile p = profiles.findByCustomerEmail(email).orElseGet(HairCareProfile::new);
        p.setCustomerEmail(email); // Never accept a customer email from the browser.
        p.setDisplayName(input.getDisplayName());
        p.setHairType(input.getHairType());
        p.setScalpType(input.getScalpType());
        p.setConcerns(input.getConcerns());
        p.setNotes(input.getNotes());
        return profiles.save(p);
    }

    public List<HairProgressRecord> getProgress(String email) {
        return progress.findByCustomerEmailOrderByRecordDateDesc(email);
    }

    @Transactional
    public HairProgressRecord addProgress(String email, HairProgressRecord input) {
        if (input.getHairLengthCm() != null && input.getHairLengthCm() < 0) {
            throw new IllegalArgumentException("Hair length cannot be negative.");
        }
        if (input.getHairFallLevel() != null && (input.getHairFallLevel() < 1 || input.getHairFallLevel() > 5)) {
            throw new IllegalArgumentException("Hair-fall level must be between 1 and 5.");
        }
        input.setId(null);
        input.setCustomerEmail(email);
        return progress.save(input);
    }

    @Transactional
    public void deleteProgress(String email, Long id) {
        HairProgressRecord record = progress.findByIdAndCustomerEmail(id, email)
                .orElseThrow(() -> new IllegalArgumentException("Progress record not found."));
        progress.delete(record);
    }
}
