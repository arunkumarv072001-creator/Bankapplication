package com.example.uniq_java_banking_Application.repository;

import com.example.uniq_java_banking_Application.entity.Document;

import java.util.List;

public interface DocumentService {

    Document saveDocument(Document document);

    Document saveDocument(Long loanId, Document document);

    List<Document> getDocumentsByLoanId(Long loanId);
}
