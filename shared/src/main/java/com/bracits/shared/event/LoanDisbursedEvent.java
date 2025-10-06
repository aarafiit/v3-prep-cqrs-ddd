package com.bracits.shared.event;

import com.bracits.shared.event.base.BaseLoanEvent;
import lombok.Builder;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class LoanDisbursedEvent extends BaseLoanEvent {
    @Builder
    public LoanDisbursedEvent(java.util.UUID loanId,
                              String accountNo,
                              Double loanAmount,
                              Integer loanTenure,
                              Double interestRate,
                              Integer status) {
        super("LOAN_DISBURSED", loanId, accountNo, loanAmount, loanTenure, interestRate, status);
    }
}
