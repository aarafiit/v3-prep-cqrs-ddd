package com.bracits.command.loan.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "accounts")
public class Account {
    @Id
    private String accountNo;
    private String accountHolderName;
    private Double balance;
}
