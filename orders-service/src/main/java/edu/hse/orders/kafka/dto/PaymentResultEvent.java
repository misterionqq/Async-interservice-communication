package edu.hse.orders.kafka.dto;

import java.util.UUID;

public record PaymentResultEvent(UUID eventId, UUID orderId, long userId, boolean success, String reason) {}