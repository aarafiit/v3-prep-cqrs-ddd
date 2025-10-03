package com.bracits.query.loan.controller;

import com.bracits.query.loan.projection.LoanView;
import com.bracits.query.loan.query.LoanQueryHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class LoanQueryController {

    private final LoanQueryHandler loanQueryHandler;

    @GetMapping("/loans")
    public List<LoanView> getAllLoans(){
        return loanQueryHandler.getAllLoans();
    }


}
