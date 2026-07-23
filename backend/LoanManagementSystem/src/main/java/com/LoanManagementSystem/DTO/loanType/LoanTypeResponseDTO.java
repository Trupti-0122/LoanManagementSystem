package com.LoanManagementSystem.DTO.loanType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanTypeResponseDTO {

    private Long id;

    private String loanName;

    private String description;

    private BigDecimal interestRate;

    private BigDecimal minimumAmount;

    private BigDecimal maximumAmount;

    private Integer minimumTenure;

    private Integer maximumTenure;

    private BigDecimal processingFee;

    private Boolean requiresCollateral;

    private Integer minimumCibilScore;

    private Boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}