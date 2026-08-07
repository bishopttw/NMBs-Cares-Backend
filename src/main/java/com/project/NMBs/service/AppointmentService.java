package com.project.NMBs.service;

import com.project.NMBs.model.Appointment;
import com.project.NMBs.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public List<Appointment> getAppointmentsByDoctor(int doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    public List<Appointment> getAppointmentsByPatient(int patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public Appointment updateStatus(int appointmentId, String status){
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found!"));
        appointment.setStatus(status);
        return appointmentRepository.save(appointment);
    }

    public Appointment updateNotes(int appointmentId, String diagnosis, String prescription, String notes, String status) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found!"));

        //UPDATE FIELDS
        if (diagnosis != null) appointment.setDiagnosis(diagnosis);
        if (diagnosis != null) appointment.setPrescription(prescription);
        if (diagnosis != null) appointment.setNotes(notes);
        if (diagnosis != null) appointment.setStatus(status);

        return appointmentRepository.save(appointment);
    }
}
