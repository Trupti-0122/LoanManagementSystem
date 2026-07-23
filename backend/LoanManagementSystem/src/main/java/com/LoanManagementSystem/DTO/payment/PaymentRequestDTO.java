package com.LoanManagementSystem.DTO.payment;

import java.math.BigDecimal;

import com.LoanManagementSystem.Enums.PaymentMethod;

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
public class PaymentRequestDTO {

    @NotNull
    @Positive
    private BigDecimal paymentAmount;

    @NotNull
    private PaymentMethod paymentMethod;

    private String paymentChannel;

    private String payerName;

    private String remarks;

    @NotNull
    private Long emiId;
}