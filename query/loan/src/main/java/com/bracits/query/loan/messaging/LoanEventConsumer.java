package com.bracits.query.loan.messaging;

import com.bracits.query.loan.projection.LoanView;
import com.bracits.query.loan.repository.LoanViewRepository;
import com.bracits.shared.event.LoanCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
@Service
@Slf4j
@RequiredArgsConstructor
public class LoanEventConsumer {

    private final LoanViewRepository loanViewRepository;

    @RabbitListener(
            queues = "${app.mq.queue}",
            containerFactory = "rabbitListenerContainerFactory"
    )
    public void handleLoanCreatedEvent(LoanCreatedEvent event) {
        log.info("Received LoanCreatedEvent: {}", event);

        LoanView loanView = new LoanView(
                event.getLoanId(),
                event.getAccountNo(),
                event.getLoanAmount(),
                event.getLoanTenure(),
                event.getInterestRate(),
                event.getStatus()
        );
        loanViewRepository.save(loanView);
    }
}
