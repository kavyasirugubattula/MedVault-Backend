package com.MedVault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.MedVault.entity.Appointment;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDoctor(String doctor);
    List<Appointment> findByName(String name);
}
