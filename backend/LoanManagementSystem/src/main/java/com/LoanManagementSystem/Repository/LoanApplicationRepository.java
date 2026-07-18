package com.LoanManagementSystem.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LoanManagementSystem.Entity.LoanApplication;
import com.LoanManagementSystem.Enums.ApplicationStatus;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {

    Optional<LoanApplication> findByApplicationNumber(String applicationNumber);

    List<LoanApplication> findByStatus(ApplicationStatus status);

    List<LoanApplication> findByCustomerId(Long customerId);

    List<LoanApplication> findByApplicationDateBetween(LocalDate startDate, LocalDate endDate);

    boolean existsByApplicationNumber(String applicationNumber);

}