package com.project.NMBs.controller;

import com.project.NMBs.dto.NotesRequest;
import com.project.NMBs.model.Appointment;
import com.project.NMBs.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "http://localhost:3000")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> getByDoctor(@PathVariable int doctorId) {
        return ResponseEntity.ok(
                appointmentService.getAppointmentsByDoctor(doctorId)
        );
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getByPatient(@PathVariable int patientId) {
        return ResponseEntity.ok(
                appointmentService.getAppointmentsByPatient(patientId)
        );
    }

    @PutMapping("/status/{appointmentId}")
    public ResponseEntity<?> updateStatus(
            @PathVariable int appointmentId,
            @RequestParam String status) {
        try {
            Appointment updated = appointmentService.updateStatus(appointmentId, status);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/notes/{appointmentId}")
    public ResponseEntity<?> updateNotes(
            @PathVariable int appointmentId,
            @RequestBody NotesRequest request) {
        try {
            Appointment updated = appointmentService.updateNotes(
                    appointmentId,
                    request.getDiagnosis(),
                    request.getPrescription(),
                    request.getNotes(),
                    request.getStatus()
            );
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
