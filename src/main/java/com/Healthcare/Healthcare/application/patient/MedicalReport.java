package com.Healthcare.Healthcare.application.patient;

import jakarta.persistence.*;

@Entity
@Table(name = "MedicalReport")
public class MedicalReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_id")
    private Long reportId;

    @Column(name = "doctor_id")
    private String doctorId;
@Lob
    @Column(name = "diagnosis")
    private String diagnosis;
@Lob
    @Column(name = "treatment_plan")
    private String treatmentPlan;
@Lob
    @Column(name = "notes")
    private String notes;

    @OneToOne
    @JoinColumn(name = "pat_id", nullable = false, unique = true)
    private Patient patient;

    // Constructors

    public MedicalReport() {
    }

    public MedicalReport(String doctorId, String diagnosis, String treatmentPlan, String notes, Patient patient) {
        this.doctorId = doctorId;
        this.diagnosis = diagnosis;
        this.treatmentPlan = treatmentPlan;
        this.notes = notes;
        this.patient = patient;
    }

    // Getters and Setters

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getTreatmentPlan() {
        return treatmentPlan;
    }

    public void setTreatmentPlan(String treatmentPlan) {
        this.treatmentPlan = treatmentPlan;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
}
