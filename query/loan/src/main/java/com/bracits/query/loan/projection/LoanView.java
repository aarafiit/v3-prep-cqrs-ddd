package com.bracits.query.loan.projection;

import com.bracits.shared.domain.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "loan_view")
public class LoanView extends BaseEntity<UUID> {

    @Id
    private UUID loanId;

    private String accountNo;
    private Double loanAmount;
    private Integer loanTenure;
    private Double interestRate;
    private Integer status;
}
