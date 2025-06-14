package edu.hse.payments.dto;
import java.math.BigDecimal;

public record AccountBalanceDto(long userId, BigDecimal balance) {}