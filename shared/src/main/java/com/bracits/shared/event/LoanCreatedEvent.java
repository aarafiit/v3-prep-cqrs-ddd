package com.bracits.shared.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanCreatedEvent implements Serializable {
    private UUID loanId;
    private String accountNo;
    private Double loanAmount;
    private Integer loanTenure;
    private Double interestRate;
    private Integer status;
}
