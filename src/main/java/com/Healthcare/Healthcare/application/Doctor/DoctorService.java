package com.Healthcare.Healthcare.application.Doctor;

import com.Healthcare.Healthcare.application.patient.Appointment;
import com.Healthcare.Healthcare.application.patient.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private AppointmentRepository appointmentRepository; // Assuming this repository exists

    @Autowired
    private DoctorRepository doctorRepository;

    @Transactional
    public void scheduleInitialAppointment(Patient patient, String doctorId) {
        // 1. Find the Doctor entity using the provided string ID
        Doctor assignedDoctor = doctorRepository.findByDoctorId(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + doctorId));

        // 2. Create a new appointment object
        Appointment newAppointment = new Appointment();
        newAppointment.setPatient(patient);
        newAppointment.setDoctor(assignedDoctor); // Set the full Doctor object
        newAppointment.setAppointmentDate(LocalDate.now().plusDays(1).toString());
        newAppointment.setAppointmentTime(LocalTime.of(9, 0).toString());
        newAppointment.setStatus("SCHEDULED");

        // 3. Save the new appointment to the database
        appointmentRepository.save(newAppointment);
    }

    public List<Doctor> getAllDoctors() {
        // Always fetch the current list from the database
        return doctorRepository.findAll();
    }

    @Transactional
    public Doctor addDoctor(Doctor doctor) {
        // Directly save the doctor to the database
        return doctorRepository.save(doctor);
    }

    public Optional<Doctor> getDoctorById(String doctorId) {
        // Correctly fetches from the database
        return doctorRepository.findByDoctorId(doctorId);
    }

    @Transactional
    public List<Doctor> addDoctors(List<Doctor> newDoctors) {
        // Use saveAll for efficiency when adding multiple doctors
        return doctorRepository.saveAll(newDoctors);
    }
}