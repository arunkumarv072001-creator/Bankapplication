package com.example.uniq_java_banking_Application.repository;

import com.example.uniq_java_banking_Application.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
