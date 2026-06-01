package com.project.NMBs.controller;

import com.project.NMBs.model.Patient;
import com.project.NMBs.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "http://localhost:3000")

public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Patient patient) {
        try {
            Patient saved = patientService.registerPatient(patient);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Patient patient) {
        try {
            Patient loggedIn = patientService.loginPatient(
                    patient.getEmail(),
                    patient.getPassword()
            );
            return ResponseEntity.ok(loggedIn);
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
