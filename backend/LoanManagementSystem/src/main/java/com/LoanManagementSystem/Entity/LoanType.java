package com.LoanManagementSystem.Entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "loan_types")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanType extends BaseEntity {

	@Column(name = "loan_name", nullable = false, unique = true, length = 100)
	private String loanName;

	@Column(length = 500)
	private String description;

	@Column(name = "interest_rate", nullable = false, precision = 5, scale = 2)
	private BigDecimal interestRate;

	@Column(name = "minimum_amount", nullable = false, precision = 15, scale = 2)
	private BigDecimal minimumAmount;

	@Column(name = "maximum_amount", nullable = false, precision = 15, scale = 2)
	private BigDecimal maximumAmount;

	@Column(name = "minimum_tenure", nullable = false)
	private Integer minimumTenure;

	@Column(name = "maximum_tenure", nullable = false)
	private Integer maximumTenure;

	@Column(name = "processing_fee", precision = 10, scale = 2)
	private BigDecimal processingFee;
	
	@Column(name = "requires_collateral", nullable = false)
	@Builder.Default
	private Boolean requiresCollateral = false;

	@Column(name = "maximum_cibil_score")
	private Integer minimumCibilScore;

	@Column(nullable = false)
	@Builder.Default
	private Boolean active = true;

	@JsonIgnore
	@Default
	@OneToMany(mappedBy = "loanType", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<LoanApplication> loanApplications = new ArrayList<>();

}