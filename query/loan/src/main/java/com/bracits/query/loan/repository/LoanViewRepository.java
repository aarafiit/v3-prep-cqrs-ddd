package com.bracits.query.loan.repository;

import com.bracits.query.loan.projection.LoanView;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LoanViewRepository extends JpaRepository<LoanView, UUID> {
}
