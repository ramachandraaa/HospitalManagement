package com.Healthcare.Healthcare.application.patient;

import jakarta.persistence.*;

@Entity
@Table(name = "Insurance")
public class Insurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "insurance_id")
    private Long insuranceId;

    @Column(name = "provider_name")
    private String providerName;

    @Column(name = "policy_number")
    private String policyNumber;
   @Lob
    @Column(name = "coverage_details")
    private String coverageDetails;

    @OneToOne
    @JoinColumn(name = "pat_id", nullable = false, unique = true)
    private Patient patient;

    // Constructors

    public Insurance() {
    }

    public Insurance(String providerName, String policyNumber, String coverageDetails, Patient patient) {
        this.providerName = providerName;
        this.policyNumber = policyNumber;
        this.coverageDetails = coverageDetails;
        this.patient = patient;
    }

    // Getters and Setters

    public Long getInsuranceId() {
        return insuranceId;
    }

    public void setInsuranceId(Long insuranceId) {
        this.insuranceId = insuranceId;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public String getCoverageDetails() {
        return coverageDetails;
    }

    public void setCoverageDetails(String coverageDetails) {
        this.coverageDetails = coverageDetails;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
}
