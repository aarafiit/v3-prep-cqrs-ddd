package com.bracits.command.loan.domain.util;

import com.bracits.command.loan.domain.Loan;
import com.bracits.shared.event.LoanApprovedEvent;
import com.bracits.shared.event.LoanCreatedEvent;
import com.bracits.shared.event.LoanDisbursedEvent;
import com.bracits.shared.event.LoanRejectedEvent;

public class LoanEventBuilder {

    public static LoanCreatedEvent buildCreatedEvent(Loan loan){
        return new LoanCreatedEvent(
                loan.getLoanId(),
                loan.getAccountNo(),
                loan.getLoanAmount(),
                loan.getLoanTenure(),
                loan.getInterestRate(),
                loan.getStatus()
        );
    }

    public static LoanApprovedEvent buildApprovedEvent(Loan loan){
        return new LoanApprovedEvent(
                loan.getLoanId(),
                loan.getAccountNo(),
                loan.getLoanAmount(),
                loan.getLoanTenure(),
                loan.getInterestRate(),
                loan.getStatus()
        );
    }

    public static LoanRejectedEvent buildRejectedEvent(Loan loan){
        return new LoanRejectedEvent(
                loan.getLoanId(),
                loan.getAccountNo(),
                loan.getLoanAmount(),
                loan.getLoanTenure(),
                loan.getInterestRate(),
                loan.getStatus()
        );
    }

    public static LoanDisbursedEvent buildDisbursedEvent(Loan loan){
        return new LoanDisbursedEvent(
                loan.getLoanId(),
                loan.getAccountNo(),
                loan.getLoanAmount(),
                loan.getLoanTenure(),
                loan.getInterestRate(),
                loan.getStatus()
        );
    }

}
