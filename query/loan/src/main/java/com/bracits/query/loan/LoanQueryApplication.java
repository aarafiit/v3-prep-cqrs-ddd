package com.bracits.query.loan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.bracits.shared","com.bracits.query.loan"})
public class LoanQueryApplication {
    public static void main(String[] args) {
        SpringApplication.run(LoanQueryApplication.class, args);
    }
}
