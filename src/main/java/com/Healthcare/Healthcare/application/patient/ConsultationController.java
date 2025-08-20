package com.Healthcare.Healthcare.application.patient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ConsultationController {

    @Autowired
    private ConsultationService consultationService;

    @Autowired
    ConsultationRequestRepository consrepo;

    @PostMapping("/consultations/request")
    public ConsultationRequest requestConsultation(@RequestBody ConsultationRequest request) {
        return consrepo.save(request);
    }

    @GetMapping("/consultations/pending")
    public List<ConsultationRequest> getPendingConsultations() {
        return consultationService.getAllPendingConsultations();
    }
}
