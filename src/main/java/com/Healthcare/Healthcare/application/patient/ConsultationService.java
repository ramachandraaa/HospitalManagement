package com.Healthcare.Healthcare.application.patient;

import com.Healthcare.Healthcare.application.patient.Appointment;
import com.Healthcare.Healthcare.application.Doctor.AppointmentRepository;
import com.Healthcare.Healthcare.application.Doctor.Doctor;
import com.Healthcare.Healthcare.application.Doctor.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class ConsultationService {

    @Autowired
    private ConsultationRequestRepository consultationRequestRepository;

    @Autowired
    private Patentrepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Transactional
    public ConsultationRequest requestConsultation(ConsultationRequest consultationRequest) {
        Patient newPatient = consultationRequest.getPatient();
        if (newPatient == null) {
            throw new IllegalArgumentException("Patient details must be provided in the consultation request.");
        }
        Patient savedPatient = patientRepository.save(newPatient);
        consultationRequest.setPatient(savedPatient);
        consultationRequest.setStatus("PENDING");
        return consultationRequestRepository.save(consultationRequest);
    }

    public ConsultationRequest getConsultationRequest(Long id) {
        return consultationRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation request not found with id: " + id));
    }

    public List<ConsultationRequest> getAllPendingConsultations() {
        return consultationRequestRepository.findByStatus("PENDING");
    }

    @Transactional
    public ConsultationRequest assignConsultation(Long id, String doctorId) {
        ConsultationRequest consultationRequest = getConsultationRequest(id);
        Patient patient = consultationRequest.getPatient();
        Doctor assignedDoctor = doctorRepository.findByDoctorId(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + doctorId));
        Appointment newAppointment = new Appointment();
        newAppointment.setPatient(patient);
        newAppointment.setDoctor(assignedDoctor);
        newAppointment.setAppointmentDate(LocalDate.now().plusDays(1).toString());
        newAppointment.setAppointmentTime(LocalTime.of(9, 0).toString());
        newAppointment.setStatus("SCHEDULED");
        appointmentRepository.save(newAppointment);
        consultationRequest.setStatus("ASSIGNED");
        return consultationRequestRepository.save(consultationRequest);
    }

    public ConsultationRequest completeConsultation(Long id) {
        ConsultationRequest consultationRequest = getConsultationRequest(id);
        consultationRequest.setStatus("COMPLETED");
        return consultationRequestRepository.save(consultationRequest);
    }
}
