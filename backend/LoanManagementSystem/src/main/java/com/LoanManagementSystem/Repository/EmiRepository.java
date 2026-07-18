package com.LoanManagementSystem.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.LoanManagementSystem.Entity.Emi;
import com.LoanManagementSystem.Enums.EmiStatus;

public interface EmiRepository extends JpaRepository<Emi, Long>,
        JpaSpecificationExecutor<Emi> {

    List<Emi> findByLoanId(Long loanId);

    List<Emi> findByStatus(EmiStatus status);

    List<Emi> findByDueDateBeforeAndStatus(
            LocalDate dueDate,
            EmiStatus status);

}