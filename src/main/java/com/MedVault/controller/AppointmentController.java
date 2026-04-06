package com.MedVault.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.MedVault.entity.Appointment;
import com.MedVault.repository.AppointmentRepository;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "http://localhost:3000")
public class AppointmentController {

    @Autowired
    private AppointmentRepository repository;

    // ✅ Create Appointment (Normal / Emergency)
    @PostMapping
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        appointment.setStatus("Pending");

        if ("Emergency".equalsIgnoreCase(appointment.getType())) {
            // Optionally, handle emergency separately if needed
            System.out.println("Emergency appointment received!");
        }

        return repository.save(appointment);
    }

    // ✅ Get All Appointments
    @GetMapping
    public List<Appointment> getAllAppointments() {
        return repository.findAll();
    }

    // ✅ Get Appointments by Doctor
    @GetMapping("/doctor/{doctor}")
    public List<Appointment> getAppointmentsByDoctor(@PathVariable String doctor) {
        return repository.findByDoctor(doctor);
    }

    // ✅ Get Appointments by Patient
    @GetMapping("/patient/{name}")
    public List<Appointment> getAppointmentsByPatientName(@PathVariable String name) {
        return repository.findByName(name);
    }

    // ✅ Update Status (Accept / Reject)
    @PutMapping("/{id}/status")
    public Appointment updateStatus(@PathVariable Long id, @RequestBody String status) {
        Appointment appointment = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(status);
        return repository.save(appointment);
    }

    // ✅ Cancel Appointment
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelAppointment(@PathVariable Long id) {
        Appointment appointment = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        if ("ACCEPTED".equalsIgnoreCase(appointment.getStatus())) {
            return ResponseEntity.badRequest().body("Accepted appointment cannot be cancelled");
        }

        repository.deleteById(id);
        return ResponseEntity.ok("Appointment cancelled successfully");
    }
}
