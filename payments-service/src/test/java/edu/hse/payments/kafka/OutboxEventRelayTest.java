package edu.hse.payments.kafka;

import edu.hse.payments.entity.OutboxEvent;
import edu.hse.payments.repository.OutboxEventRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OutboxEventRelayTest {

    @Mock
    private OutboxEventRepository outboxEventRepository;

    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;

    @InjectMocks
    private OutboxEventRelay outboxEventRelay;

    @Test
    @DisplayName("Should send and delete events when outbox is not empty")
    void relayOutboxEvents_whenEventsExist_sendsAndDelete() {
        OutboxEvent event = new OutboxEvent();
        event.setTopic("test-topic");
        event.setPayload("test-payload");
        when(outboxEventRepository.findTop100ByOrderByCreatedAtAsc()).thenReturn(List.of(event));

        outboxEventRelay.relayOutboxEvents();

        verify(kafkaTemplate, times(1)).send("test-topic", "test-payload");
        verify(outboxEventRepository, times(1)).delete(event);
    }

    @Test
    @DisplayName("Should do nothing when outbox is empty")
    void relayOutboxEvents_whenNoEvents_doesNothing() {
        when(outboxEventRepository.findTop100ByOrderByCreatedAtAsc()).thenReturn(Collections.emptyList());

        outboxEventRelay.relayOutboxEvents();

        verify(kafkaTemplate, never()).send(anyString(), anyString());
        verify(outboxEventRepository, never()).delete(any());
    }
}