package com.LoanManagementSystem.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LoanManagementSystem.Entity.LoanType;

public interface LoanTypeRepository extends JpaRepository<LoanType, Long> {

    Optional<LoanType> findByLoanName(String loanName);

    boolean existsByLoanName(String loanName);

}