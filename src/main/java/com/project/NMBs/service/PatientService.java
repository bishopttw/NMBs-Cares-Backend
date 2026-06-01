package com.project.NMBs.service;

import com.project.NMBs.model.Patient;
import com.project.NMBs.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public Patient registerPatient(Patient patient) {
//        CHECK IF EMAIL ALREADY EXISTS.
        if (patientRepository.existsByEmail(patient.getEmail())) {
            throw new RuntimeException("Email has already been registered!");
        }

//        ENCRYPT PASSWORD BEFORE SAVING
        patient.setPassword(passwordEncoder.encode(patient.getPassword()));
        return patientRepository.save(patient);
    }

    public Patient loginPatient(String email, String password) {
//        FIND PATIENT BY EMAIL
        System.out.println("Email: " + email);
        System.out.println("Password received: "+ password);

        Patient patient = patientRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient not found!"));

//        CHECK PASSWORD
        System.out.println("DB Password: " + patient.getPassword());
        System.out.println("Matches: " + passwordEncoder.matches(password, patient.getPassword()));

        if(!passwordEncoder.matches(password, patient.getPassword())){
            throw new RuntimeException("Invalid password!");
        }
        return patient;
    }
}
