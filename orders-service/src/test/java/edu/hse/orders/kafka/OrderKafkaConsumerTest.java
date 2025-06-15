package edu.hse.orders.kafka;

import edu.hse.orders.kafka.dto.PaymentResultEvent;
import edu.hse.orders.service.OrderService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderKafkaConsumerTest {

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderKafkaConsumer orderKafkaConsumer;

    @Test
    @DisplayName("Should call OrderService when a valid payment result is received")
    void listenPaymentResults_whenValidEvent_callsService() {
        PaymentResultEvent event = new PaymentResultEvent(UUID.randomUUID(), UUID.randomUUID(), 1L, true, "");

        orderKafkaConsumer.listenPaymentResults(event);

        verify(orderService, times(1)).updateOrderStatus(event.orderId(), event.success());
    }

    @Test
    @DisplayName("Should handle exceptions from OrderService gracefully")
    void listenPaymentResults_whenServiceThrowsException_doesNotPropagate() {
        PaymentResultEvent event = new PaymentResultEvent(UUID.randomUUID(), UUID.randomUUID(), 1L, true, "");
        doThrow(new RuntimeException("DB error")).when(orderService).updateOrderStatus(any(), anyBoolean());

        assertDoesNotThrow(() -> orderKafkaConsumer.listenPaymentResults(event));
        verify(orderService, times(1)).updateOrderStatus(event.orderId(), event.success());
    }
}