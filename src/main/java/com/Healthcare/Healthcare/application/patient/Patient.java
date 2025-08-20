package com.Healthcare.Healthcare.application.patient;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;

@Entity
@Table(name = "Patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pat_id;

    @Column(nullable = false)
    private String name;

    private int age;

    @Column(name = "blood_group")
    private String bloodGroup;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Lob
    private String address;

    // One-to-one relationships with other entities

    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL)
    private Admission admission;

    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL)
    private Insurance insurance;

    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL)
    @Autowired
    private Appointment appointment;

    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL)
    private MedicalReport medicalReport;

    // Getters and Setters

    public int getPat_id() {
        return pat_id;
    }

    public void setPat_id(int pat_id) {
        this.pat_id = pat_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Admission getAdmission() {
        return admission;
    }

    public void setAdmission(Admission admission) {
        this.admission = admission;
        if (admission != null) {
            admission.setPatient(this);
        }
    }

    public Insurance getInsurance() {
        return insurance;
    }

    public void setInsurance(Insurance insurance) {
        this.insurance = insurance;
        if (insurance != null) {
            insurance.setPatient(this);
        }
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
        if (appointment != null) {
            appointment.setPatient(this);
        }
    }

    public MedicalReport getMedicalReport() {
        return medicalReport;
    }

    public void setMedicalReport(MedicalReport medicalReport) {
        this.medicalReport = medicalReport;
        if (medicalReport != null) {
            medicalReport.setPatient(this);
        }
    }
}
