package com.bracits.shared.event;

import com.bracits.shared.event.base.BaseLoanEvent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.util.UUID;
@NoArgsConstructor
public class LoanCreatedEvent extends BaseLoanEvent {

    @Builder
    public LoanCreatedEvent(UUID loanId,
                            String accountNo,
                            Double loanAmount,
                            Integer loanTenure,
                            Double interestRate,
                            Integer status) {
        super("LOAN_CREATED", loanId, accountNo, loanAmount, loanTenure, interestRate, status);
    }
}

