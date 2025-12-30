package com.example.uniq_java_banking_Application.repository;

import com.example.uniq_java_banking_Application.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
}