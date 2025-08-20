package com.Healthcare.Healthcare.application.Doctor;

import com.Healthcare.Healthcare.application.patient.Appointment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class doctorController {
    @Autowired
    DoctorService doctorService;
    @PostMapping("/api/doctors/add")
    public void addDoctors(@RequestBody List<Doctor> doctors) {
        doctorService.addDoctors(doctors);
    }

}

