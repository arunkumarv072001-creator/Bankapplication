package com.example.uniq_java_banking_Application.repository;

import com.example.uniq_java_banking_Application.entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ManagerRepository extends JpaRepository<Manager, Long> {
}
