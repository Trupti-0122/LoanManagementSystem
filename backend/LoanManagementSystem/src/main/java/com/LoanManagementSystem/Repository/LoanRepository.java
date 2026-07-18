package com.LoanManagementSystem.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LoanManagementSystem.Entity.Loan;
import com.LoanManagementSystem.Enums.LoanStatus;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    Optional<Loan> findByLoanNumber(String loanNumber);

    List<Loan> findByStatus(LoanStatus status);

    Optional<Loan> findByLoanApplicationId(Long loanApplicationId);

    List<Loan> findByDisbursementDateBetween(LocalDate startDate, LocalDate endDate);

    boolean existsByLoanNumber(String loanNumber);

}