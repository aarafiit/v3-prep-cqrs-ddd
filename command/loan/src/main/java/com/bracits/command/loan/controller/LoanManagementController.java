package com.bracits.command.loan.controller;

import com.bracits.command.loan.service.LoanManagementService;
import com.bracits.shared.dto.LoanDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class LoanManagementController {

    private final LoanManagementService loanManagementService;

    @PostMapping("/loans")
    public ResponseEntity<?> createLoan(@RequestBody LoanDto loan){
        UUID loanId = loanManagementService.createLoan(loan);
        return ResponseEntity.ok("Loan created");
    }

    @PutMapping("/loans/disburse")
    public ResponseEntity<?> disburseLoan(@RequestParam UUID loanId){
        loanManagementService.disburseLoan(loanId);
        return ResponseEntity.ok("Loan disbursed");
    }


    @PutMapping("loans/approve")
    public ResponseEntity<?> approveLoan(@RequestParam UUID loanId){
        loanManagementService.approveLoan(loanId);
        return ResponseEntity.ok("Loan approved");
    }

    @PutMapping("loans/reject")
    public ResponseEntity<?> rejectLoan(@RequestParam UUID loanId){
        loanManagementService.rejectLoan(loanId);
        return ResponseEntity.ok("Loan rejected");
    }
}
