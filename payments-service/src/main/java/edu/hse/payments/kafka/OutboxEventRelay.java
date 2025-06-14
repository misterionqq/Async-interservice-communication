package edu.hse.payments.kafka;

import edu.hse.payments.entity.OutboxEvent;
import edu.hse.payments.repository.OutboxEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class OutboxEventRelay {

    private final OutboxEventRepository outboxEventRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(fixedDelay = 10000)
    @Transactional
    public void relayOutboxEvents() {
        List<OutboxEvent> events = outboxEventRepository.findTop100ByOrderByCreatedAtAsc();
        if (!events.isEmpty()) {
            log.info("Found {} events in outbox to relay", events.size());
            for (OutboxEvent event : events) {
                kafkaTemplate.send(event.getTopic(), event.getPayload());
                outboxEventRepository.delete(event);
            }
        }
    }
}