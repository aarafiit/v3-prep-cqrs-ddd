package com.bracits.shared.event.base;

import com.bracits.shared.event.LoanApprovedEvent;
import com.bracits.shared.event.LoanCreatedEvent;
import com.bracits.shared.event.LoanDisbursedEvent;
import com.bracits.shared.event.LoanRejectedEvent;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.UUID;

@Getter
@Setter
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "eventType",
        include = JsonTypeInfo.As.EXISTING_PROPERTY
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = LoanCreatedEvent.class, name = "LOAN_CREATED"),
        @JsonSubTypes.Type(value = LoanApprovedEvent.class, name = "LOAN_APPROVED"),
        @JsonSubTypes.Type(value = LoanRejectedEvent.class, name = "LOAN_REJECTED"),
        @JsonSubTypes.Type(value = LoanDisbursedEvent.class, name = "LOAN_DISBURSED")
})
public abstract class BaseLoanEvent implements Serializable {
    protected final String eventType;
    protected final UUID loanId;
    protected final String accountNo;
    protected final Double loanAmount;
    protected final Integer loanTenure;
    protected final Double interestRate;
    protected final Integer status;

    protected BaseLoanEvent(String eventType, UUID loanId, String accountNo,
                            Double loanAmount, Integer loanTenure,
                            Double interestRate, Integer status) {
        this.eventType = eventType;
        this.loanId = loanId;
        this.accountNo = accountNo;
        this.loanAmount = loanAmount;
        this.loanTenure = loanTenure;
        this.interestRate = interestRate;
        this.status = status;
    }

    protected BaseLoanEvent() {
        this.eventType = null;
        this.loanId = null;
        this.accountNo = null;
        this.loanAmount = null;
        this.loanTenure = null;
        this.interestRate = null;
        this.status = null;
    }
}
