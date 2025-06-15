package edu.hse.payments.kafka;

import edu.hse.payments.kafka.dto.PaymentRequestEvent;
import edu.hse.payments.service.PaymentsService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentKafkaConsumerTest {

    @Mock
    private PaymentsService paymentsService;

    @InjectMocks
    private PaymentKafkaConsumer paymentKafkaConsumer;

    @Test
    @DisplayName("Should call PaymentsService when a valid event is received")
    void listenPaymentRequests_whenValidEvent_callsService() {
        PaymentRequestEvent event = new PaymentRequestEvent(UUID.randomUUID(), UUID.randomUUID(), 1L, BigDecimal.TEN);

        paymentKafkaConsumer.listenPaymentRequests(event);

        verify(paymentsService, times(1)).processPaymentRequest(event);
    }

    @Test
    @DisplayName("Should handle exceptions from PaymentsService gracefully")
    void listenPaymentRequests_whenServiceThrowsException_doesNotPropagate() {
        PaymentRequestEvent event = new PaymentRequestEvent(UUID.randomUUID(), UUID.randomUUID(), 1L, BigDecimal.TEN);
        doThrow(new RuntimeException("Database is down")).when(paymentsService).processPaymentRequest(event);

        assertDoesNotThrow(() -> paymentKafkaConsumer.listenPaymentRequests(event));

        verify(paymentsService, times(1)).processPaymentRequest(event);
    }
}