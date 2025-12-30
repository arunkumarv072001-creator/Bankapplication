package com.example.uniq_java_banking_Application.entity;

import com.example.uniq_java_banking_Application.enums.DocumentStatus;
import com.example.uniq_java_banking_Application.enums.VerificationStage;
import jakarta.persistence.*;

@Entity
public class Verification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VerificationStage verificationStage;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentStatus documentStatus;

}

