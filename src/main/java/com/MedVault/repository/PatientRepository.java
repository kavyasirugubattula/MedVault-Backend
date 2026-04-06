package com.MedVault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.MedVault.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    // Optional: find by userId if needed later
    Patient findByUserId(Long userId);
}
