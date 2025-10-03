package com.bracits.shared.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoanDto {
    private UUID loanId;
    private String accountNo;
    private Double loanAmount;
    private Integer loanTenure;
    private Double interestRate;
    private Integer status;
}
