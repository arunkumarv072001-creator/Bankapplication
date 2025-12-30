package com.example.uniq_java_banking_Application.entity;

import com.example.uniq_java_banking_Application.enums.LoanType;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanType loanType;

    @Column(nullable = false)
    private double loanAmount;

    @Column(nullable = false)
    private int tenureYears;

    private double interest;

    private double totalAmount;
}