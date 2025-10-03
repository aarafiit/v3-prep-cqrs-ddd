package com.bracits.query.loan.repository;

import com.bracits.query.loan.projection.LoanView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanViewRepository extends JpaRepository<LoanView, String> {
}
