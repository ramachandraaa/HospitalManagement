package com.Healthcare.Healthcare.application.patient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Patentrepository extends JpaRepository<Patient,Integer> {
    // This interface will automatically provide CRUD operations for the Patient entity
    // Additional custom query methods can be defined here if needed

}
