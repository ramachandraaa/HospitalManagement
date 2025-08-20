package com.Healthcare.Healthcare.application.patient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PatientController {
    @Autowired
    adminService service;
    @PostMapping("/api/patient/add")
   public void addpatients(@RequestBody Patient patient)
    {
        service.addPatient(patient);
    }
    @PostMapping("/api/patient/addpatient")
    public ResponseEntity<Patient> addpatient(@RequestBody Patient patient)
    {
     Patient createdPatient=   service.createPatientAndScheduleAppointment(patient);
     return ResponseEntity.ok(createdPatient);
    }


}
