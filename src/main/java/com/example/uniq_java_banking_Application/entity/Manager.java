package com.example.uniq_java_banking_Application.entity;

import com.example.uniq_java_banking_Application.enums.LoanStatus;
import com.example.uniq_java_banking_Application.enums.Role;
import com.example.uniq_java_banking_Application.enums.VerificationStage;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.uniq_java_banking_Application.enums.DocumentType;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class Manager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus loanStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentType documentType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VerificationStage verificationStage;
}
