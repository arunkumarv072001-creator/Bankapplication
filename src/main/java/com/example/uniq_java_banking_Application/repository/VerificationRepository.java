package com.example.uniq_java_banking_Application.repository;

import com.example.uniq_java_banking_Application.entity.Verification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VerificationRepository extends JpaRepository<Verification, Long> {
}
