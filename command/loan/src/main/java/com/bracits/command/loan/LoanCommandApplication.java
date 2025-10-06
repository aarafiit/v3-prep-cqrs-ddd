package com.bracits.command.loan;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(scanBasePackages = {"com.bracits.command.loan", "com.bracits.shared"})
@EntityScan(basePackages = {
        "com.bracits.command.loan.domain",
        "com.bracits.shared.domain"
})
@EnableJpaRepositories(basePackages = {
        "com.bracits.command.loan.repository"
})
@EnableScheduling
public class LoanCommandApplication {
    public static void main(String[] args) {
        SpringApplication.run(LoanCommandApplication.class, args);
    }
}
