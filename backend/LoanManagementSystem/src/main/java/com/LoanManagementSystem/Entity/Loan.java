package com.LoanManagementSystem.Entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.LoanManagementSystem.Enums.LoanStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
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
@Table(name = "loans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan extends BaseEntity {

	@Column(name = "loan_number", nullable = false, unique = true, length = 20)
	private String loanNumber;

	@Column(name = "approved_amount", nullable = false, precision = 15, scale = 2)
	private BigDecimal approvedAmount;

	@Column(name = "interest_rate", nullable = false, precision = 5, scale = 2)
	private BigDecimal interestRate;

	@Column(name = "tenure_months", nullable = false)
	private Integer tenureMonths;

	@Column(name = "emi_amount", nullable = false, precision = 15, scale = 2)
	private BigDecimal emiAmount;

	@Column(name = "total_interest", nullable = false, precision = 15, scale = 2)
	private BigDecimal totalInterest;

	@Column(name = "total_amount", nullable = false, precision = 15, scale = 2)
	private BigDecimal totalAmount;

	@Column(name = "disbursement_date", nullable = false)
	private LocalDate disbursementDate;

	@Column(name = "maturity_date", nullable = false)
	private LocalDate maturityDate;
	@Column(name = "outstanding_balance", precision = 15, scale = 2)
	private BigDecimal outstandingBalance;

	@Column(name = "paid_amount", precision = 15, scale = 2)
	private BigDecimal paidAmount;

	@Column(name = "next_emi_date")
	private LocalDate nextEmiDate;

	@Column(name = "last_payment_date")
	private LocalDate lastPaymentDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@Builder.Default
	private LoanStatus status = LoanStatus.ACTIVE;

	// ==========================
	// Loan Application
	// ==========================

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "loan_application_id", nullable = false, unique = true)
	private LoanApplication loanApplication;

	// ==========================
	// EMI List
	// ==========================

	@JsonIgnore
	@Default
	@OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	private List<Emi> emis = new ArrayList<>();

	// ==========================
	// Loan Status History
	// ==========================

	@JsonIgnore
	@Default
	@OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	private List<LoanStatusHistory> loanStatusHistories = new ArrayList<>();

}