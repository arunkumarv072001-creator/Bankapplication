package com.example.uniq_java_banking_Application.service;

import com.example.uniq_java_banking_Application.entity.Loan;
import com.example.uniq_java_banking_Application.enums.LoanType;
import com.example.uniq_java_banking_Application.repository.LoanRepository;
import jakarta.persistence.Enumerated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.uniq_java_banking_Application.enums.LoanType.*;

@Service
public class LoanService {

    @Autowired
    private LoanRepository loanRepository;

    @Enumerated
    public double getInterestRate(LoanType Type) {
        return switch (Type) {
            case HOUSE_LONE -> 8.0;
            case ASSET_LONE -> 10.0;
            case EDUCATION_LONE -> 6.0;
            case FORMER_LONE -> 5.0;
        };
    }

    public double calculateInterest(double amount, double rate, int years) {
        return (amount * rate * years) / 100;
    }

    public double calculateTotal(double amount, double interest) {
        return amount + interest;
    }

    public Loan saveLoan(Loan loan) {
        double rate = getInterestRate(loan.getLoanType());
        double interest = calculateInterest(
                loan.getLoanAmount(),
                rate,
                loan.getTenureYears()
        );

        double total = calculateTotal(loan.getLoanAmount(), interest);

        loan.setInterest(interest);
        loan.setTotalAmount(total);

        return loanRepository.save(loan);
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public Loan getLoanById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found with ID: " + id));
    }

    public void deleteLoan(Long id) {
        loanRepository.deleteById(id);
    }
}