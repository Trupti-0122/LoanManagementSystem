package com.LoanManagementSystem.DTO.loanApplication;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.LoanManagementSystem.Enums.ApplicationStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplicationRequestDTO {

    @NotNull
    private BigDecimal requestedAmount;

    @NotNull
    @Positive
    private Integer requestedTenure;

    private String purpose;

    private ApplicationStatus status;

    private String remarks;

    private String applicationSource;

    private String submittedBy;

    private LocalDate expectedDisbursementDate;

    private String rejectionReason;

    @NotNull
    private Long customerId;

    @NotNull
    private Long loanTypeId;
}