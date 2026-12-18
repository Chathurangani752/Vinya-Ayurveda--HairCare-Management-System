package com.vinyaayurveda.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hair_care_profile")
public class HairCareProfile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_email", nullable = false, unique = true)
    private String customerEmail;

    private String displayName;
    private String hairType;
    private String scalpType;

    @Column(length = 700)
    private String concerns;

    @Column(length = 1200)
    private String notes;

    public HairCareProfile() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }
    public String getHairType() { return hairType; }
    public void setHairType(String hairType) { this.hairType = hairType; }
    public String getScalpType() { return scalpType; }
    public void setScalpType(String scalpType) { this.scalpType = scalpType; }
    public String getConcerns() { return concerns; }
    public void setConcerns(String concerns) { this.concerns = concerns; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
