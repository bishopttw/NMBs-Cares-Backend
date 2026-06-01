package com.project.NMBs.controller;

import com.project.NMBs.dto.SymptomRequest;
import com.project.NMBs.model.Appointment;
import com.project.NMBs.service.SymptomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/symptoms")
@CrossOrigin(origins = "http://localhost:3000")
public class SymptomController {

    @Autowired
    private SymptomService symptomService;

    @PostMapping("/submit")
    public ResponseEntity<?> submitSymptoms(@RequestBody SymptomRequest request) {
        try {
            Appointment appointment = symptomService.submitSymptoms(
                    request.getPatientId(),
                    request.getCategory(),
                    request.getDescription()
            );
            return ResponseEntity.ok(appointment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
