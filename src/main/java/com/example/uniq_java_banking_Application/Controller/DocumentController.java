package com.example.uniq_java_banking_Application.Controller;

import com.example.uniq_java_banking_Application.entity.Document;
import com.example.uniq_java_banking_Application.repository.DocumentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    // Create Document for a Loan
    @PostMapping("/loan/{loanId}")
    public Document createDocument(@PathVariable Long loanId,
                                   @RequestBody Document document) {
        return documentService.saveDocument(loanId, document);
    }

    // Get Documents by Loan ID
    @GetMapping("/loan/{loanId}")
    public List<Document> getDocuments(@PathVariable Long loanId) {
        return documentService.getDocumentsByLoanId(loanId);
    }
    @PostMapping("/documents")
    public Document save(@RequestBody Document document) {
        return documentService.saveDocument(document);
    }
}
