package com.bracits.shared.event;

import com.bracits.shared.event.base.BaseLoanEvent;
import lombok.Builder;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class LoanApprovedEvent extends BaseLoanEvent {
    @Builder
    public LoanApprovedEvent(java.util.UUID loanId,
                             String accountNo,
                             Double loanAmount,
                             Integer loanTenure,
                             Double interestRate,
                             Integer status) {
        super("LOAN_APPROVED", loanId, accountNo, loanAmount, loanTenure, interestRate, status);
    }
}
