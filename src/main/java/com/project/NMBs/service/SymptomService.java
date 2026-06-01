package com.project.NMBs.service;

import com.project.NMBs.model.Appointment;
import com.project.NMBs.model.Doctor;
import com.project.NMBs.model.Patient;
import com.project.NMBs.model.Symptom;
import com.project.NMBs.repository.AppointmentRepository;
import com.project.NMBs.repository.PatientRepository;
import com.project.NMBs.repository.DoctorRepository;
import com.project.NMBs.repository.SymptomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SymptomService {

    @Autowired
    private SymptomRepository symptomRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment submitSymptoms(int patientId, String category, String description) {

//        FIND THE PATIENT
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found!"));

//        SAVE THE SYMPTOM
        Symptom symptom = new Symptom();
        symptom.setPatient(patient);
        symptom.setCategory(category);
        symptom.setDescription(description);
        symptom.setSubmittedAt(LocalDateTime.now());
        Symptom savedSymptom = symptomRepository.save(symptom);

//        MATCH DOCTOR BY SPECIALIZATION BASED ON CATEGORY
        String specialization = mapCategoryToSpecialization(category);
        List<Doctor> matchedDoctors = doctorRepository.findBySpecialization(specialization);

        if (matchedDoctors.isEmpty()) {
            throw new RuntimeException("No doctor available for this category!");
        }

//        TAKE THE FIRST DOCTOR AVAILABLE
        int randomIndex = (int) (Math.random() * matchedDoctors.size());
        Doctor matchedDoctor = matchedDoctors.get(randomIndex);

//        CREATE APPOINTMENT
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(matchedDoctor);
        appointment.setSymptom(savedSymptom);
        appointment.setStatus("Pending");
        appointment.setCreatedAt(LocalDateTime.now().plusMinutes(5));

        return appointmentRepository.save(appointment);
    }

    private String mapCategoryToSpecialization(String category) {
        switch (category) {
            case "Heart Issues":
                return "Cardiologist";
            case "Eye Problems":
                return "Ophthalmologist";
            case "Tooth Problems":
                return "Dentist";
            case "Skin Disease":
                return "Dermatologist";
            case "Mental Health":
                return "Psychiatrist";
            case "Child Care":
                return "Pediatrician";
            case "Fever & Flu":
                return "General Practitioner";
            default:
                return "General Practitioner";
        }
    }
}
