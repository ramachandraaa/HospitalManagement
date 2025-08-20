package com.Healthcare.Healthcare.application.patient;

import com.Healthcare.Healthcare.application.Doctor.Doctor;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;

@Entity
@Table(name = "Admission")
public class Admission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "admission_id")
    private Long admissionId;

    // --- This section is corrected ---
    @ManyToOne // Defines the relationship: Many Admissions can link to One Doctor
    @JoinColumn(name = "doctor_id")
    @Autowired// Creates the actual foreign key column in the database// Creates the actual foreign key column in the database
    private Doctor doctor;
    // --- Correction ends ---

    @Column(name = "admission_date")
    private String admissionDate;

    @Column(name = "discharge_date")
    private String dischargeDate;

    @Lob
    @Column(name = "reason_for_admission")
    private String reasonForAdmission;

    @OneToOne
    @JoinColumn(name = "pat_id", nullable = false, unique = true)
    private Patient patient;

    // Constructors
    public Admission() {
    }

    public Admission(Long admissionId, Doctor doctor, String admissionDate, String dischargeDate, String reasonForAdmission, Patient patient) {
        this.admissionId = admissionId;
        this.doctor = doctor;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
        this.reasonForAdmission = reasonForAdmission;
        this.patient = patient;
    }

    public Long getAdmissionId() {
        return admissionId;
    }

    public Admission setAdmissionId(Long admissionId) {
        this.admissionId = admissionId;
        return this;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Admission setDoctor(Doctor doctor) {
        this.doctor = doctor;
        return this;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public Admission setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
        return this;
    }

    public String getDischargeDate() {
        return dischargeDate;
    }

    public Admission setDischargeDate(String dischargeDate) {
        this.dischargeDate = dischargeDate;
        return this;
    }

    public String getReasonForAdmission() {
        return reasonForAdmission;
    }

    public Admission setReasonForAdmission(String reasonForAdmission) {
        this.reasonForAdmission = reasonForAdmission;
        return this;
    }

    public Patient getPatient() {
        return patient;
    }

    public Admission setPatient(Patient patient) {
        this.patient = patient;
        return this;
    }
}
