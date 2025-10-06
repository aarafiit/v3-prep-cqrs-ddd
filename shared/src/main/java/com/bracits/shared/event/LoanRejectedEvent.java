package com.bracits.shared.event;

import com.bracits.shared.event.base.BaseLoanEvent;
import lombok.Builder;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class LoanRejectedEvent extends BaseLoanEvent {
    @Builder
    public LoanRejectedEvent(java.util.UUID loanId,
                             String accountNo,
                             Double loanAmount,
                             Integer loanTenure,
                             Double interestRate,
                             Integer status) {
        super("LOAN_REJECTED", loanId, accountNo, loanAmount, loanTenure, interestRate, status);
    }
}
