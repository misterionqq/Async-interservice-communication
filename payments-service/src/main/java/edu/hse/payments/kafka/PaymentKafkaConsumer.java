package edu.hse.payments.kafka;

import edu.hse.payments.kafka.dto.PaymentRequestEvent;
import edu.hse.payments.service.PaymentsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentKafkaConsumer {

    private final PaymentsService paymentsService;

    @KafkaListener(topics = "orders.payment-requests", groupId = "payments-group")
    public void listenPaymentRequests(PaymentRequestEvent event) {
        log.info("Received payment request event: {}", event);
        try {
            paymentsService.processPaymentRequest(event);
        } catch (Exception e) {
            log.error("Error processing payment request for order {}: {}", event.orderId(), e.getMessage());
            // В ролике было еще про Dead Letter Queue (DLQ), но в тз нет необходимости его делать :)
        }
    }
}