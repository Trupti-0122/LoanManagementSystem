package com.LoanManagementSystem.Entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.LoanManagementSystem.Enums.ApplicationStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "loan_applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplication extends BaseEntity {

    @Column(name = "application_number", nullable = false, unique = true, length = 20)
    private String applicationNumber;

    @Column(name = "application_date", nullable = false)
    private LocalDate applicationDate;

    @Column(name = "requested_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedAmount;

    @Column(name = "requested_tenure", nullable = false)
    private Integer requestedTenure;

    @Column(length = 500)
    private String purpose;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ApplicationStatus status = ApplicationStatus.PENDING;

    @Column(length = 500)
    private String remarks;
    
    @Column(name = "application_source", length = 30)
    private String applicationSource;
    
    @Column(name = "submitted_by", length = 50)
    private String submittedBy;
    
    @Column(name = "expected_disbursement_date")
    private LocalDate expectedDisbursementDate;
    
    @Column(name = "rejection_reason", length = 500)
    private String rejectionReason;

    // ==========================
    // Customer
    // ==========================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    // ==========================
    // Loan Type
    // ==========================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_type_id", nullable = false)
    private LoanType loanType;

    // ==========================
    // Documents
    // ==========================

    @JsonIgnore
    @Default
    @OneToMany(
            mappedBy = "loanApplication",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private List<Document> documents = new ArrayList<>();

    // ==========================
    // Loan
    // ==========================

    @JsonIgnore
    @OneToOne(
            mappedBy = "loanApplication",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private Loan loan;

}