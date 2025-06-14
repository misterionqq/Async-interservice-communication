package edu.hse.payments.dto;
import java.math.BigDecimal;

public record TopUpRequestDto(long userId, BigDecimal amount) {}