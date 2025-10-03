package com.bracits.query.loan.query;

import com.bracits.query.loan.projection.LoanView;
import com.bracits.query.loan.repository.LoanViewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanQueryHandler {

    private final LoanViewRepository loanViewRepository;

    public List<LoanView> getAllLoans() {
        return loanViewRepository.findAll();
    }
}
