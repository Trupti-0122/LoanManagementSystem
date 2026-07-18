package com.LoanManagementSystem.Entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.LoanManagementSystem.Enums.EmiStatus;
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
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "emis")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Emi extends BaseEntity {

	@Column(name = "emi_number", nullable = false, unique = true, length = 20)
	private String emiNumber;

	@Column(name = "installment_number", nullable = false)
	private Integer installmentNumber;

	@Column(name = "principal_amount", nullable = false, precision = 15, scale = 2)
	private BigDecimal principalAmount;

	@Column(name = "interest_amount", nullable = false, precision = 15, scale = 2)
	private BigDecimal interestAmount;

	@Column(name = "emi_amount", nullable = false, precision = 15, scale = 2)
	private BigDecimal emiAmount;

	@Column(name = "paid_amount", precision = 15, scale = 2)
	@Builder.Default
	private BigDecimal paidAmount = BigDecimal.ZERO;

	@Column(name = "remaining_amount", precision = 15, scale = 2)
	private BigDecimal remainingAmount;

	@Column(name = "due_date", nullable = false)
	private LocalDate dueDate;

	@Column(name = "payment_date")
	private LocalDate paymentDate;

	@Column(name = "late_fee", precision = 10, scale = 2)
	@Builder.Default
	private BigDecimal lateFee = BigDecimal.ZERO;

	@Column(name = "days_overdue")
	@Builder.Default
	private Integer daysOverdue = 0;

	@Column(name = "remarks", length = 500)
	private String remarks;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@Builder.Default
	private EmiStatus status = EmiStatus.PENDING;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "loan_id", nullable = false)
	private Loan loan;

	@JsonIgnore
	@Default
	@OneToMany(mappedBy = "emi", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	private List<Payment> payments = new ArrayList<>();

}