package com.MedVault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.MedVault.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    // Optional: find by userId if needed later
    Doctor findByUserId(Long userId);
}
