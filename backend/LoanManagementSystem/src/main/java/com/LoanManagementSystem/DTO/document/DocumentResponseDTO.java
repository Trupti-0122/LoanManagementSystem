package com.LoanManagementSystem.DTO.document;

import java.time.LocalDateTime;

import com.LoanManagementSystem.Enums.DocumentType;
import com.LoanManagementSystem.Enums.VerificationStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentResponseDTO {

    private Long id;

    private String documentNumber;

    private DocumentType documentType;

    private String fileName;

    private String originalFileName;

    private String filePath;

    private Long fileSize;

    private String contentType;

    private LocalDateTime uploadedAt;

    private VerificationStatus verificationStatus;

    private LocalDateTime verifiedAt;

    private String verificationRemarks;

    private Long loanApplicationId;

    private String applicationNumber;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}