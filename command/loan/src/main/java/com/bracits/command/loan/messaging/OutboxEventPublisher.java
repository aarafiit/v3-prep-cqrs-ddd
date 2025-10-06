package com.bracits.command.loan.messaging;

import com.bracits.command.loan.repository.OutboxEventRepository;
import com.bracits.shared.domain.OutboxEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OutboxEventPublisher {

    private final OutboxEventRepository outboxRepository;
    private final RabbitTemplate rabbitTemplate;

    @Value("${app.mq.exchange}")
    private String exchange;

    @Scheduled(fixedDelay = 5000)
    public void publishPendingEvents() {
        List<OutboxEvent> events = outboxRepository.findByStatus(OutboxEvent.Status.PENDING);

        for (OutboxEvent event : events) {
            try {
                rabbitTemplate.convertAndSend(
                        exchange,
                        resolveRoutingKey(event.getEventType()),
                        event.getPayload()
                );
                event.setStatus(OutboxEvent.Status.PROCESSED);
            } catch (Exception e) {
                event.setStatus(OutboxEvent.Status.FAILED);
            }
            outboxRepository.save(event);
        }
    }

    private String resolveRoutingKey(String eventType) {
        return switch (eventType) {
            case "LoanCreatedEvent" -> "loan.created";
            case "LoanApprovedEvent" -> "loan.approved";
            case "LoanRejectedEvent" -> "loan.rejected";
            case "LoanDisbursedEvent" -> "loan.disbursed";
            default -> "loan.unknown";
        };
    }
}
