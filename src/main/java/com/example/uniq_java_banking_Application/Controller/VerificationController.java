package com.example.uniq_java_banking_Application.Controller;

import com.example.uniq_java_banking_Application.enums.DocumentStatus;
import com.example.uniq_java_banking_Application.service.VerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/verify")
public class VerificationController {

    private final VerificationService verificationService;

    public VerificationController(VerificationService verificationService) {
        this.verificationService = verificationService;
    }

    @PostMapping("/sub-manager")
    public DocumentStatus subManagerVerify(@RequestParam boolean isValid) {
        return verificationService.subManagerVerify(isValid);
    }
}