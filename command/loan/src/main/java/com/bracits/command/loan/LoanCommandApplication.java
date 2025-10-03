package com.bracits.command.loan;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;

@SpringBootApplication(scanBasePackages = {"com.bracits.command.loan", "com.bracits.shared"})
public class LoanCommandApplication {
    public static void main(String[] args) {
        SpringApplication.run(LoanCommandApplication.class, args);
    }
}
