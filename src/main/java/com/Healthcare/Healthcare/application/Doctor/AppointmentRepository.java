package com.Healthcare.Healthcare.application.Doctor;

import com.Healthcare.Healthcare.application.patient.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment,Integer> {

}
