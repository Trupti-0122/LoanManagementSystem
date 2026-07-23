package com.LoanManagementSystem.DTO.loanType;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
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
public class LoanTypeRequestDTO {

    @NotBlank(message = "Loan name is required")
    private String loanName;

    private String description;

    @NotNull(message = "Interest rate is required")
    @DecimalMin(value = "0.01")
    private BigDecimal interestRate;

    @NotNull
    @Positive
    private BigDecimal minimumAmount;

    @NotNull
    @Positive
    private BigDecimal maximumAmount;

    @NotNull
    @Positive
    private Integer minimumTenure;

    @NotNull
    @Positive
    private Integer maximumTenure;

    private BigDecimal processingFee;

    private Boolean requiresCollateral;

    private Integer minimumCibilScore;

    private Boolean active;
}