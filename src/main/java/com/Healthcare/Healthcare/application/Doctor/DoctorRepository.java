package com.Healthcare.Healthcare.application.Doctor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
    // This interface will automatically provide CRUD operations for the Doctor entity
    // Additional custom query methods can be defined here if needed
    Optional<Doctor> findByDoctorId(String doctorId);

    List<Doctor> findBySpecialization(String specialization);

}
