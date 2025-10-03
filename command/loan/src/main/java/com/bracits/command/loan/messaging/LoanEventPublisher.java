package com.bracits.command.loan.messaging;

import com.bracits.shared.event.LoanCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoanEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.mq.exchange}")
    private String exchange;

    @Value("${app.mq.routing.created}")
    private String loanCreatedRouting;

    public void publishLoanEvent(LoanCreatedEvent event) {
        rabbitTemplate.convertAndSend(
                exchange,
                loanCreatedRouting,
                event
        );
    }
}
