package com.LoanManagementSystem.DTO.loan;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.LoanManagementSystem.Enums.LoanStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanResponseDTO {

    private Long id;

    private String loanNumber;

    private BigDecimal approvedAmount;

    private BigDecimal interestRate;

    private Integer tenureMonths;

    private BigDecimal emiAmount;

    private BigDecimal totalInterest;

    private BigDecimal totalAmount;

    private LocalDate disbursementDate;

    private LocalDate maturityDate;

    private BigDecimal outstandingBalance;

    private BigDecimal paidAmount;

    private LocalDate nextEmiDate;

    private LocalDate lastPaymentDate;

    private LoanStatus status;

    private Long loanApplicationId;

    private String applicationNumber;

    private String customerName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}