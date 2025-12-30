package com.example.uniq_java_banking_Application.service.impl;


import com.example.uniq_java_banking_Application.entity.Document;
import com.example.uniq_java_banking_Application.enums.DocumentType;
import com.example.uniq_java_banking_Application.repository.DocumentRepository;
import com.example.uniq_java_banking_Application.repository.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentServiceImpl implements DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    @Override
    public Document saveDocument(Document document) {

        // ✅ Optional validation in service layer
        if (document.getDocumentType() == null) {
            throw new IllegalArgumentException("DocumentType is mandatory");
        }

        // Example: specific enum check
        if (document.getDocumentType() == DocumentType.AADHAAR) {
            System.out.println("Aadhaar document received");
        }

        return documentRepository.save(document);
    }

    @Override
    public Document saveDocument(Long loanId, Document document) {
        return null;
    }

    @Override
    public List<Document> getDocumentsByLoanId(Long loanId) {
        return List.of();
    }
}