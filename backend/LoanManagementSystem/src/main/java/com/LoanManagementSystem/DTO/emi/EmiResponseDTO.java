package com.LoanManagementSystem.DTO.emi;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.LoanManagementSystem.Enums.EmiStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmiResponseDTO {

    private Long id;

    private String emiNumber;

    private Integer installmentNumber;

    private BigDecimal principalAmount;

    private BigDecimal interestAmount;

    private BigDecimal emiAmount;

    private BigDecimal paidAmount;

    private BigDecimal remainingAmount;

    private LocalDate dueDate;

    private LocalDate paymentDate;

    private BigDecimal lateFee;

    private Integer daysOverdue;

    private String remarks;

    private EmiStatus status;

    private Long loanId;

    private String loanNumber;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}