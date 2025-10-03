package com.bracits.command.loan.repository;

import com.bracits.command.loan.domain.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LoanRepo extends JpaRepository<Loan, UUID> {
}
