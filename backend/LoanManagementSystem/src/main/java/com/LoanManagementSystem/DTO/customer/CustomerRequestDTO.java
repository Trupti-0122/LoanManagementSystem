package com.LoanManagementSystem.DTO.customer;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.LoanManagementSystem.Enums.Gender;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerRequestDTO {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Gender is required")
    private Gender gender;

    @NotNull(message = "Date of birth is required")
    private LocalDate dateOfBirth;

    @Email(message = "Invalid email")
    private String email;

    @Pattern(regexp = "^[6-9][0-9]{9}$",
            message = "Invalid mobile number")
    private String mobileNumber;

    @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$",
            message = "Invalid PAN number")
    private String panNumber;

    @Pattern(regexp = "^[0-9]{12}$",
            message = "Invalid Aadhaar number")
    private String aadhaarNumber;

    @Positive(message = "Monthly income must be greater than zero")
    private BigDecimal monthlyIncome;

    @NotBlank
    private String occupation;

    @NotBlank
    private String address;

    @NotBlank
    private String city;

    @NotBlank
    private String state;

    @NotBlank
    private String country;

    @Pattern(regexp = "^[0-9]{6}$",
            message = "Invalid PIN code")
    private String pincode;

}