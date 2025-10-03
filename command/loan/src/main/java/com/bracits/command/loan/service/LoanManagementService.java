package com.bracits.command.loan.service;

import com.bracits.command.loan.domain.Loan;
import com.bracits.command.loan.mapper.LoanMapper;
import com.bracits.command.loan.messaging.LoanEventPublisher;
import com.bracits.command.loan.repository.LoanRepo;
import com.bracits.shared.dto.LoanDto;
import com.bracits.shared.enums.LoanProposalStatus;
import com.bracits.shared.event.LoanCreatedEvent;
import com.bracits.shared.exception.InvalidLoanException;
import com.bracits.shared.exception.LoanAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LoanManagementService {

    private final LoanRepo loanRepository;
    private final LoanMapper loanMapper;
    private final LoanEventPublisher loanEventPublisher;

    public UUID createLoan(LoanDto loanDto) {

        if (loanDto.getLoanId() != null && loanRepository.findById(loanDto.getLoanId()).isPresent()) {
            throw new LoanAlreadyExistsException("Loan with ID " + loanDto.getLoanId() + " already exists");
        }

        if (loanDto.getLoanAmount() <= 0 || loanDto.getLoanAmount() > 10_000_000) {
            throw new InvalidLoanException("Loan amount must be between 1 and 10,000,000");
        }

        if (loanDto.getLoanTenure() <= 0 || loanDto.getLoanTenure() > 30) {
            throw new InvalidLoanException("Loan tenure must be between 1 and 30 years");
        }

        if (loanDto.getInterestRate() < 0 || loanDto.getInterestRate() > 20) {
            throw new InvalidLoanException("Interest rate must be between 0% and 20%");
        }

        Loan loan = loanMapper.toDomain(loanDto);
        loanRepository.save(loan);

        loanEventPublisher.publishLoanEvent(new LoanCreatedEvent(
                loan.getLoanId(),
                loan.getAccountNo(),
                loan.getLoanAmount(),
                loan.getLoanTenure(),
                loan.getInterestRate(),
                loan.getStatus()
        ));

        return loan.getLoanId();

    }


    public void disburseLoan(UUID loanId) {
        Optional<Loan> loanOptional = Optional.ofNullable(
                loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"))
        );

        Loan loan = loanOptional.get();

        if(loan.getStatus().equals(LoanProposalStatus.APPROVED.getId())){
            loan.setStatus(LoanProposalStatus.DISBURSED.getId());
            loanRepository.save(loan);
        }
    }

    public void approveLoan(UUID loanId) {
        Optional<Loan> loanOptional = Optional.ofNullable(
                loanRepository.findById(loanId)
                        .orElseThrow(() -> new RuntimeException("Loan not found"))
        );

        Loan loan = loanOptional.get();

        if(loan.getStatus().equals(LoanProposalStatus.PENDING.getId())){
            loan.setStatus(LoanProposalStatus.APPROVED.getId());
            loanRepository.save(loan);
        }
    }

    public void rejectLoan(UUID loanId) {
        Optional<Loan> loanOptional = Optional.ofNullable(
                loanRepository.findById(loanId)
                        .orElseThrow(() -> new RuntimeException("Loan not found"))
        );

        Loan loan = loanOptional.get();

        if(loan.getStatus().equals(LoanProposalStatus.PENDING.getId())){
            loan.setStatus(LoanProposalStatus.REJECTED.getId());
            loanRepository.save(loan);
        }
    }
}
