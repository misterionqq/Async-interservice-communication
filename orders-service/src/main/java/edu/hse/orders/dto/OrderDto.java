package edu.hse.orders.dto;

import edu.hse.orders.entity.Order;
import edu.hse.orders.enums.OrderStatus;
import java.math.BigDecimal;
import java.util.UUID;

public record OrderDto(
        UUID id,
        long userId,
        BigDecimal amount,
        String description,
        OrderStatus status
) {

    public static OrderDto fromEntity(Order order) {
        return new OrderDto(
                order.getId(),
                order.getUserId(),
                order.getAmount(),
                order.getDescription(),
                order.getStatus()
        );
    }
}