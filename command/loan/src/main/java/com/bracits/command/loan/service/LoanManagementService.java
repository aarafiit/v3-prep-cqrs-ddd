package com.bracits.command.loan.service;

import com.bracits.command.loan.domain.Loan;
import com.bracits.command.loan.domain.util.LoanEventBuilder;
import com.bracits.command.loan.mapper.LoanMapper;
import com.bracits.command.loan.messaging.LoanEventPublisher;
import com.bracits.command.loan.repository.AccountRepository;
import com.bracits.command.loan.repository.LoanRepo;
import com.bracits.command.loan.repository.OutboxEventRepository;
import com.bracits.shared.domain.OutboxEvent;
import com.bracits.shared.dto.LoanDto;
import com.bracits.shared.enums.LoanProposalStatus;
import com.bracits.shared.event.LoanApprovedEvent;
import com.bracits.shared.event.LoanCreatedEvent;
import com.bracits.shared.event.LoanDisbursedEvent;
import com.bracits.shared.event.LoanRejectedEvent;
import com.bracits.shared.exception.BaseTranslatableException;
import com.bracits.shared.exception.InvalidLoanProposalException;
import com.bracits.shared.exception.LoanAlreadyExistsException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LoanManagementService {

    private final LoanRepo loanRepository;
    private final LoanMapper loanMapper;
    private final LoanEventPublisher loanEventPublisher;
    private final AccountRepository accountRepository;
    private final ObjectMapper objectMapper;
    private final OutboxEventRepository outboxEventRepository;


    @Transactional
    public UUID createLoan(LoanDto loanDto) {

        if (loanDto.getLoanId() != null && loanRepository.findById(loanDto.getLoanId()).isPresent()) {
            throw new LoanAlreadyExistsException("Loan with ID " + loanDto.getLoanId() + " already exists");
        }

        if (loanDto.getLoanAmount() <= 0 || loanDto.getLoanAmount() > 10_000_000) {
            throw new InvalidLoanProposalException("Loan amount must be between 1 and 10,000,000");
        }

        if (loanDto.getLoanTenure() <= 0 || loanDto.getLoanTenure() > 30) {
            throw new InvalidLoanProposalException("Loan tenure must be between 1 and 30 months.");
        }

        if (loanDto.getInterestRate() < 0 || loanDto.getInterestRate() > 20) {
            throw new InvalidLoanProposalException("Interest rate must be between 0% and 20%");
        }

        if(accountRepository.findById(loanDto.getAccountNo()).isEmpty()){
            throw new BaseTranslatableException("Account not found");
        }

        Loan loan = loanMapper.toDomain(loanDto);
        loanRepository.save(loan);

        LoanCreatedEvent loanCreatedEvent = LoanEventBuilder.buildCreatedEvent(loan);

        String payload;
        try {
            payload = objectMapper.writeValueAsString(loanCreatedEvent);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize event", e);
        }

        OutboxEvent event = OutboxEvent.builder()
                .aggregateType("Loan")
                .aggregateId(loan.getLoanId())
                .eventType("LoanCreatedEvent")
                .payload(payload)
                .status(OutboxEvent.Status.PENDING)
                .createdAt(Instant.now())
                .build();

        outboxEventRepository.save(event);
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

        LoanDisbursedEvent loanDisbursedEvent = LoanEventBuilder.buildDisbursedEvent(loan);

        String payload;
        try {
            payload = objectMapper.writeValueAsString(loanDisbursedEvent);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize event", e);
        }

        OutboxEvent event = OutboxEvent.builder()
                .aggregateType("Loan")
                .aggregateId(loan.getLoanId())
                .eventType("LoanDisbursedEvent")
                .payload(payload)
                .status(OutboxEvent.Status.PENDING)
                .createdAt(Instant.now())
                .build();

        outboxEventRepository.save(event);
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

        LoanApprovedEvent loanApprovedEvent = LoanEventBuilder.buildApprovedEvent(loan);

        String payload;
        try {
            payload = objectMapper.writeValueAsString(loanApprovedEvent);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize event", e);
        }

        OutboxEvent event = OutboxEvent.builder()
                .aggregateType("Loan")
                .aggregateId(loan.getLoanId())
                .eventType("LoanApprovedEvent")
                .payload(payload)
                .status(OutboxEvent.Status.PENDING)
                .createdAt(Instant.now())
                .build();

        outboxEventRepository.save(event);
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

        LoanRejectedEvent loanRejectedEvent = LoanEventBuilder.buildRejectedEvent(loan);

        String payload;
        try {
            payload = objectMapper.writeValueAsString(loanRejectedEvent);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize event", e);
        }

        OutboxEvent event = OutboxEvent.builder()
                .aggregateType("Loan")
                .aggregateId(loan.getLoanId())
                .eventType("LoanRejectedEvent")
                .payload(payload)
                .status(OutboxEvent.Status.PENDING)
                .createdAt(Instant.now())
                .build();

        outboxEventRepository.save(event);
    }
}
