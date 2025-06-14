package edu.hse.orders.dto;

import java.math.BigDecimal;

public record CreateOrderRequestDto(long userId, BigDecimal amount, String description) {}
