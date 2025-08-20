package com.Healthcare.Healthcare.application.patient;

import com.Healthcare.Healthcare.application.Doctor.Doctor;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;

@Entity
@Table(name = "Appointment")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "appointment_id")
    private Long appointmentId;

    //    @Column(name = "doctor_ids")
    @ManyToOne
    @JoinColumn(name = "doctor_id", referencedColumnName = "doctor_id", nullable = false)
    private Doctor doctorId;

    @Column(name = "appointment_date")
    private String appointmentDate;

    @Column(name = "appointment_time")
    private String appointmentTime;

    @Column(name = "status")
    private String status;

    @OneToOne
    @JoinColumn(name = "pat_id", nullable = false, unique = true)
    private Patient patient;

//    @ManyToOne
//    @JoinColumn(name = "doctor_identity")// This links to the Doctor table
//    private Doctor doctor;

    // Constructors

    public Appointment() {
    }

    public Appointment(Doctor doctorId, String appointmentDate, String appointmentTime, String status, Patient patient) {
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.patient = patient;
    }

    // Getters and Setters

    public Long getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getDoctorId() {

        return doctorId.getDoctorId(); // Assuming Doctor has a method getDoctorId()
    }

    public void setDoctorId(String doctorId) {

        this.doctorId.setDoctorId(doctorId);// Assuming Doctor has a method getDoctorId()
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void setDoctor(Doctor doctor) {
        this.doctorId = doctor;
    }

    public Doctor getDoctor() {
        return doctorId;
    }
}