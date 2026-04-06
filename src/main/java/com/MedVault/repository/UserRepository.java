package com.MedVault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.MedVault.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    // Find user by email (used for login and registration check)
    User findByEmail(String email);
}
