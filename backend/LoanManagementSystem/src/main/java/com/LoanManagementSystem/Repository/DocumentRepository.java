package com.LoanManagementSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LoanManagementSystem.Entity.Document;
import com.LoanManagementSystem.Enums.DocumentType;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    List<Document> findByLoanApplicationId(Long loanApplicationId);

    List<Document> findByDocumentType(DocumentType documentType);

}