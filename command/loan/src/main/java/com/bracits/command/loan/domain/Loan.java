package com.bracits.command.loan.domain;

import com.bracits.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.util.UUID;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "loans")
public class Loan extends BaseEntity<UUID> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID loanId;
    private String accountNo;
    private Double loanAmount;
    private Integer loanTenure;
    private Double interestRate;

    @ColumnDefault("1")
    private Integer status;

}