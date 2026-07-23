package com.LoanManagementSystem.DTO.payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.LoanManagementSystem.Enums.PaymentMethod;
import com.LoanManagementSystem.Enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponseDTO {

    private Long id;

    private String paymentNumber;

    private String receiptNumber;

    private String transactionReference;

    private BigDecimal paymentAmount;

    private LocalDateTime paymentDate;

    private String paymentChannel;

    private String payerName;

    private String collectedBy;

    private Boolean reconciled;

    private PaymentMethod paymentMethod;

    private PaymentStatus status;

    private String gatewayName;

    private String gatewayTransactionId;

    private String remarks;

    private Long emiId;

    private String emiNumber;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}