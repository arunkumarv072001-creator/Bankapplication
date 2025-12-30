package com.example.uniq_java_banking_Application.repository;

import com.example.uniq_java_banking_Application.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {

    List<Document> findByLoan_Id(Long loanId);
}