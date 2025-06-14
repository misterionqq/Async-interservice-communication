package edu.hse.orders.kafka;

import edu.hse.orders.kafka.dto.PaymentResultEvent;
import edu.hse.orders.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderKafkaConsumer {

    private final OrderService orderService;

    @KafkaListener(topics = "payments.payment-results", groupId = "orders-group")
    public void listenPaymentResults(PaymentResultEvent event) {
        log.info("Received payment result event: {}", event);
        try {
            orderService.updateOrderStatus(event.orderId(), event.success());
        } catch (Exception e) {
            log.error("Error processing payment result for order {}: {}", event.orderId(), e.getMessage());
            // В ролике было еще про Dead Letter Queue (DLQ), но в тз нет необходимости его делать :)
        }
    }
}