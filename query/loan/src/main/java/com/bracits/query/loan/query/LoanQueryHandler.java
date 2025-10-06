package com.bracits.query.loan.query;

import com.bracits.query.loan.projection.LoanView;
import com.bracits.query.loan.repository.LoanViewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LoanQueryHandler {

    private final LoanViewRepository loanViewRepository;

    public List<LoanView> getAllLoans() {
        return loanViewRepository.findAll();
    }

    public LoanView getLoanById(UUID loanId) {

        Optional<LoanView> loanOptional = Optional.ofNullable(
                loanViewRepository.findById(loanId)
                        .orElseThrow(() -> new RuntimeException("Loan not found"))
        );

        return loanOptional.get();
    }
}
