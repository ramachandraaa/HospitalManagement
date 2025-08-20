package com.Healthcare.Healthcare.application.patient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; // You will need to inject this
import org.springframework.transaction.annotation.Transactional;

import com.Healthcare.Healthcare.application.Doctor.Doctor;
import com.Healthcare.Healthcare.application.Doctor.DoctorRepository;
import com.Healthcare.Healthcare.application.Doctor.DoctorService;

@Service 
public class adminService {
    @Autowired
    Patentrepository repo;

    @Autowired
    DoctorRepository doctorRepository; // Add this dependency

    @Autowired
    DoctorService doctorService;

    @Transactional
    public Patient createPatientAndScheduleAppointment(Patient patient) {
        // 1. Check if there's an admission record with a doctor.
        if (patient.getAdmission() != null && patient.getAdmission().getDoctor() != null) {
            // 2. Get the string ID from the transient doctor object provided in the JSON.
            String doctorId = patient.getAdmission().getDoctor().getDoctorId();
            if (doctorId == null) {
                throw new RuntimeException("Doctor ID must be provided in the admission details.");
            }

            // 3. Fetch the persistent Doctor instance from the database.
            Doctor persistentDoctor = doctorRepository.findByDoctorId(doctorId)
                    .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + doctorId));

            // 4. Replace the transient Doctor object with the persistent one.
            patient.getAdmission().setDoctor(persistentDoctor);
        }

        // 5. Now, save the patient. Hibernate can now link to the existing doctor.
        Patient savedPatient = repo.save(patient);

        // 6. The rest of the trigger logic for the appointment remains the same.
        if (savedPatient.getAdmission() != null && savedPatient.getAdmission().getDoctor() != null) {
            String assignedDoctorId = savedPatient.getAdmission().getDoctor().getDoctorId();
            doctorService.scheduleInitialAppointment(savedPatient, assignedDoctorId);
        }

        return savedPatient;
    }

    public void addPatient(Patient patient) {

        repo.save(patient);
    }
   
    public void deletePatient(Integer patientId) {
        if (!repo.existsById(patientId)) {
            throw new RuntimeException("Patient not found with ID: " + patientId);
        }
        repo.deleteById(patientId);
    }

}