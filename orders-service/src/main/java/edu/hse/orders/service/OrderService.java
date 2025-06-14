package edu.hse.orders.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.hse.orders.dto.CreateOrderRequestDto;
import edu.hse.orders.dto.OrderDto;
import edu.hse.orders.entity.Order;
import edu.hse.orders.entity.OutboxEvent;
import edu.hse.orders.enums.OrderStatus;
import edu.hse.orders.exception.OrderNotFoundException;
import edu.hse.orders.kafka.dto.PaymentRequestEvent;
import edu.hse.orders.repository.OrderRepository;
import edu.hse.orders.repository.OutboxEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private static final String PAYMENT_REQUESTS_TOPIC = "orders.payment-requests";

    private final OrderRepository orderRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final ObjectMapper objectMapper;

    @Transactional
    public OrderDto createOrder(CreateOrderRequestDto request) {
        Order order = new Order();
        order.setUserId(request.userId());
        order.setAmount(request.amount());
        order.setDescription(request.description());
        order.setStatus(OrderStatus.NEW);
        orderRepository.save(order);
        log.info("Saved new order {} for user {}", order.getId(), order.getUserId());

        createOutboxEvent(order);

        return OrderDto.fromEntity(order);
    }

    @Transactional
    public void updateOrderStatus(UUID orderId, boolean paymentSuccess) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order with id " + orderId + " not found."));

        order.setStatus(paymentSuccess ? OrderStatus.FINISHED : OrderStatus.CANCELLED);
        orderRepository.save(order);
        log.info("Updated order {} status to {}", orderId, order.getStatus());
    }

    public List<OrderDto> getOrdersByUserId(long userId) {
        return orderRepository.findByUserId(userId).stream()
                .map(OrderDto::fromEntity)
                .collect(Collectors.toList());
    }



    public OrderDto getOrderById(UUID orderId) {
        return orderRepository.findById(orderId)
                .map(OrderDto::fromEntity)
                .orElseThrow(() -> new OrderNotFoundException("Order with id " + orderId + " not found."));
    }

    @SneakyThrows
    private void createOutboxEvent(Order order) {
        PaymentRequestEvent eventPayload = new PaymentRequestEvent(
                UUID.randomUUID(),
                order.getId(),
                order.getUserId(),
                order.getAmount()
        );

        OutboxEvent outboxEvent = new OutboxEvent();
        outboxEvent.setTopic(PAYMENT_REQUESTS_TOPIC);
        outboxEvent.setPayload(objectMapper.writeValueAsString(eventPayload));
        outboxEventRepository.save(outboxEvent);
        log.info("Created outbox event for order {}", order.getId());
    }
}