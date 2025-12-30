package com.example.uniq_java_banking_Application.service;

import com.example.uniq_java_banking_Application.enums.DocumentStatus;
import org.springframework.stereotype.Service;

@Service
public class VerificationService {

    // Sub Manager verification
    public DocumentStatus subManagerVerify(boolean isValid) {

        if (isValid) {
            return DocumentStatus.VERIFIED;
        } else {
            return DocumentStatus.REJECTED;
        }
    }

    // Main Manager verification
    public DocumentStatus mainManagerVerify(DocumentStatus currentStatus) {

        if (currentStatus == DocumentStatus.VERIFIED) {
            return DocumentStatus.VERIFIED; // Final approval
        } else {
            return DocumentStatus.REJECTED;
        }
    }
}