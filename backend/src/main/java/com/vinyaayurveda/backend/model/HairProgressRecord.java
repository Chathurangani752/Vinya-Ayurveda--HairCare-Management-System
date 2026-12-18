package com.vinyaayurveda.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "hair_progress_record")
public class HairProgressRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_email", nullable = false)
    private String customerEmail;

    @Column(nullable = false)
    private LocalDate recordDate;

    private Double hairLengthCm;
    private Integer hairFallLevel; // customer observation from 1 (low) to 5 (high)

    @Column(length = 300)
    private String productOrTreatment;

    @Column(length = 1200)
    private String notes;

    public HairProgressRecord() {}

    @PrePersist
    void setDefaultDate() { if (recordDate == null) recordDate = LocalDate.now(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public LocalDate getRecordDate() { return recordDate; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }
    public Double getHairLengthCm() { return hairLengthCm; }
    public void setHairLengthCm(Double hairLengthCm) { this.hairLengthCm = hairLengthCm; }
    public Integer getHairFallLevel() { return hairFallLevel; }
    public void setHairFallLevel(Integer hairFallLevel) { this.hairFallLevel = hairFallLevel; }
    public String getProductOrTreatment() { return productOrTreatment; }
    public void setProductOrTreatment(String productOrTreatment) { this.productOrTreatment = productOrTreatment; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
