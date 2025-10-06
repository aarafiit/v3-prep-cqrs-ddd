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

    @Value("${app.mq.routing.approved}")
    private String loanApprovedRouting;

    @Value("${app.mq.routing.rejected}")
    private String loanRejectedRouting;

    @Value("${app.mq.routing.disbursed}")
    private String loanDisbursedRouting;


    public void publishLoanCreatedEvent(LoanCreatedEvent event) {
        rabbitTemplate.convertAndSend(
                exchange,
                loanCreatedRouting,
                event
        );
    }

    public void publishLoanApprovedEvent(LoanCreatedEvent event) {
        rabbitTemplate.convertAndSend(
                exchange,
                "loan.approved",
                event
        );
    }

    public void publishLoanRejectedEvent(LoanCreatedEvent event) {
        rabbitTemplate.convertAndSend(
                exchange,
                "loan.rejected",
                event
        );
    }

    public void publishLoanDisbursedEvent(LoanCreatedEvent event) {
        rabbitTemplate.convertAndSend(
                exchange,
                "loan.disbursed",
                event
        );
    }


}
