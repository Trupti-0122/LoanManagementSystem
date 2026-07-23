package com.LoanManagementSystem.DTO.loanApplication;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.LoanManagementSystem.Enums.ApplicationStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplicationResponseDTO {

    private Long id;

    private String applicationNumber;

    private LocalDate applicationDate;

    private BigDecimal requestedAmount;

    private Integer requestedTenure;

    private String purpose;

    private ApplicationStatus status;

    private String remarks;

    private String applicationSource;

    private String submittedBy;

    private LocalDate expectedDisbursementDate;

    private String rejectionReason;

    private Long customerId;

    private String customerName;

    private Long loanTypeId;

    private String loanTypeName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}