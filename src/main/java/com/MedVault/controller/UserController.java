package com.MedVault.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.MedVault.entity.User;
import com.MedVault.entity.Patient;
import com.MedVault.entity.Doctor;
import com.MedVault.repository.UserRepository;
import com.MedVault.repository.PatientRepository;
import com.MedVault.repository.DoctorRepository;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000") 
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    // ----------------------
    // User Registration
    // ----------------------
    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {
        // Check if email already exists
        if (userRepository.findByEmail(user.getEmail()) != null) {
            return "This email is already registered. Please log in to continue.";
        }

        // Save user in users table
        User savedUser = userRepository.save(user);

        // Save in patient or doctor table depending on role
        if ("PATIENT".equalsIgnoreCase(user.getRole())) {
            Patient patient = new Patient();
            patient.setUserId(savedUser.getId());
            patientRepository.save(patient);
        } else if ("DOCTOR".equalsIgnoreCase(user.getRole())) {
            Doctor doctor = new Doctor();
            doctor.setUserId(savedUser.getId());
            doctorRepository.save(doctor);
        }

        return "User registered successfully!";
    }

    // ----------------------
    // User Login
    // ----------------------
    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {
        User existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser == null) {
            return "Email not found!";
        }

        if (!existingUser.getPassword().equals(user.getPassword())) {
            return "Incorrect password!";
        }

        return "Login Successful! Role:" + existingUser.getRole();
    }
}
