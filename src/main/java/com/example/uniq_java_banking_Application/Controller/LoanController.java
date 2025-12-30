package com.example.uniq_java_banking_Application.Controller;


import com.example.uniq_java_banking_Application.entity.Loan;
import com.example.uniq_java_banking_Application.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;


    @PostMapping("/create")
    public Loan createLoan(@RequestBody Loan loan) {
        return loanService.saveLoan(loan);
    }


    @GetMapping("/all")
    public List<Loan> getAllLoans() {
        return loanService.getAllLoans();
    }


    @GetMapping("/{id}")
    public Loan getLoanById(@PathVariable Long id) {
        return loanService.getLoanById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteLoan(@PathVariable Long id) {
        loanService.deleteLoan(id);
        return "Loan deleted successfully";
    }
}
