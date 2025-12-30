package com.example.uniq_java_banking_Application.entity;

import com.example.uniq_java_banking_Application.enums.DocumentType;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING) // VERY IMPORTANT
    private DocumentType documentType;

    private String documentNumber;

    // getters & setters
}
