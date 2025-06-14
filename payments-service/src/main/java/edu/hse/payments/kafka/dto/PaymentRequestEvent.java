package edu.hse.payments.kafka.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentRequestEvent(UUID eventId, UUID orderId, long userId, BigDecimal amount) {}