package com.LoanManagementSystem.DTO.customer;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerResponseDTO {

    private Long id;

    private String customerNumber;

    private String firstName;

    private String lastName;

    private String fullName;

    private String gender;

    private LocalDate dateOfBirth;

    private String email;

    private String mobileNumber;

    private String panNumber;

    private String aadhaarNumber;

    private BigDecimal monthlyIncome;

    private String occupation;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String state;

    private String country;

    private String pinCode;

    private Boolean active;

    private LocalDateTime createdAt;

}