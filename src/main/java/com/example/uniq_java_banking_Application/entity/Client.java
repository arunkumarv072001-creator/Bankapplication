package com.example.uniq_java_banking_Application.entity;

import com.example.uniq_java_banking_Application.enums.DocumentType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Client {

    // Getters & Setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    private String name;
    private String address;
    private String phone;
    private double income;
    private int creditScore;



    public Client() {
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentType documentType;

    // Optional constructor for manual creation
    public Client(String name, String address, String phone, double income, int creditScore) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.income = income;
        this.creditScore = creditScore;
    }

}
