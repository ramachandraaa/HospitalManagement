package com.Healthcare.Healthcare.application.patient;

import jakarta.persistence.*;

@Entity
@Table(name = "consultation")
public class ConsultationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // This field replaces 'patientName' and links to the Patient entity.
    // CascadeType.PERSIST ensures that when we save the ConsultationRequest,
    // the associated new Patient is also saved.
    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "pat_id", nullable = false)
    private Patient patient;

    @Column(nullable = false)
    private String symptoms;

    private String status; // e.g., PENDING, ASSIGNED, COMPLETED

    // --- Constructors ---
    public ConsultationRequest() {
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
