package com.bracits.query.loan.messaging;


import com.bracits.query.loan.projection.LoanView;
import com.bracits.query.loan.repository.LoanViewRepository;
import com.bracits.shared.event.LoanApprovedEvent;
import com.bracits.shared.event.LoanCreatedEvent;
import com.bracits.shared.event.LoanDisbursedEvent;
import com.bracits.shared.event.LoanRejectedEvent;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LoanEventConsumer {

    private final LoanViewRepository loanViewRepository;
    private final ObjectMapper objectMapper;

    @RabbitListener(
            queues = "${app.mq.queue}",
            containerFactory = "rabbitListenerContainerFactory"
    )
    public void handleLoanEvent(String payload) {
        try {
            JsonNode jsonNode = objectMapper.readTree(payload);
            String eventType = jsonNode.get("eventType").asText();

            log.info("Received Loan Event - Type: {}, LoanId: {}", eventType, jsonNode.get("loanId").asText());

            switch (eventType) {
                case "LOAN_CREATED" -> {
                    LoanCreatedEvent event = objectMapper.readValue(payload, LoanCreatedEvent.class);
                    handleLoanCreated(event);
                }
                case "LOAN_APPROVED" -> {
                    LoanApprovedEvent event = objectMapper.readValue(payload, LoanApprovedEvent.class);
                    handleLoanApproved(event);
                }
                case "LOAN_REJECTED" -> {
                    LoanRejectedEvent event = objectMapper.readValue(payload, LoanRejectedEvent.class);
                    handleLoanRejected(event);
                }
                case "LOAN_DISBURSED" -> {
                    LoanDisbursedEvent event = objectMapper.readValue(payload, LoanDisbursedEvent.class);
                    handleLoanDisbursed(event);
                }
                default -> log.warn("Unknown event type: {}", eventType);
            }
        } catch (Exception e) {
            log.error("Failed to process loan event payload: {}", payload, e);
        }
    }

    private void handleLoanCreated(LoanCreatedEvent event) {
        LoanView loanView = new LoanView(
                event.getLoanId(),
                event.getAccountNo(),
                event.getLoanAmount(),
                event.getLoanTenure(),
                event.getInterestRate(),
                event.getStatus()
        );
        loanViewRepository.save(loanView);
        log.info("Loan view created for loan: {}", event.getLoanId());
    }

    private void handleLoanApproved(LoanApprovedEvent event) {
        LoanView loanView = loanViewRepository.findById(event.getLoanId())
                .orElseThrow(() -> new RuntimeException("Loan view not found for: " + event.getLoanId()));
        loanView.setStatus(event.getStatus());
        loanViewRepository.save(loanView);
        log.info("Loan approved: {}", event.getLoanId());
    }

    private void handleLoanRejected(LoanRejectedEvent event) {
        LoanView loanView = loanViewRepository.findById(event.getLoanId())
                .orElseThrow(() -> new RuntimeException("Loan view not found for: " + event.getLoanId()));
        loanView.setStatus(event.getStatus());
        loanViewRepository.save(loanView);
        log.info("Loan rejected: {}", event.getLoanId());
    }

    private void handleLoanDisbursed(LoanDisbursedEvent event) {
        LoanView loanView = loanViewRepository.findById(event.getLoanId())
                .orElseThrow(() -> new RuntimeException("Loan view not found for: " + event.getLoanId()));
        loanView.setStatus(event.getStatus());
        loanViewRepository.save(loanView);
        log.info("Loan disbursed: {}", event.getLoanId());
    }
}
