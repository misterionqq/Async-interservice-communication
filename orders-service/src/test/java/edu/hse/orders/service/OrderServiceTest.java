package edu.hse.orders.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.hse.orders.dto.CreateOrderRequestDto;
import edu.hse.orders.dto.OrderDto;
import edu.hse.orders.entity.Order;
import edu.hse.orders.entity.OutboxEvent;
import edu.hse.orders.enums.OrderStatus;
import edu.hse.orders.exception.OrderNotFoundException;
import edu.hse.orders.repository.OrderRepository;
import edu.hse.orders.repository.OutboxEventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OutboxEventRepository outboxEventRepository;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private OrderService orderService;

    private CreateOrderRequestDto createOrderRequestDto;
    private Order testOrder;

    @BeforeEach
    void setUp() {
        createOrderRequestDto = new CreateOrderRequestDto(
                123L,
                new BigDecimal("250.00"),
                "Test order"
        );

        testOrder = new Order();
        testOrder.setId(UUID.randomUUID());
        testOrder.setUserId(123L);
        testOrder.setAmount(new BigDecimal("250.00"));
        testOrder.setStatus(OrderStatus.NEW);
    }

    @Test
    @DisplayName("Should create order with NEW status and create an outbox event")
    void createOrder_shouldSaveOrderAndCreateOutboxEvent() throws Exception {
        when(objectMapper.writeValueAsString(any())).thenReturn("{\"message\":\"test\"}");
        when(orderRepository.save(any(Order.class))).thenReturn(testOrder);

        OrderDto result = orderService.createOrder(createOrderRequestDto);

        assertNotNull(result);
        assertEquals(OrderStatus.NEW, result.status());

        verify(orderRepository, times(1)).save(any(Order.class));
        verify(outboxEventRepository, times(1)).save(any(OutboxEvent.class));
    }

    @Test
    @DisplayName("Should update order status to FINISHED on successful payment")
    void updateOrderStatus_onSuccess_setsStatusToFinished() {
        when(orderRepository.findById(testOrder.getId())).thenReturn(Optional.of(testOrder));

        orderService.updateOrderStatus(testOrder.getId(), true);

        ArgumentCaptor<Order> orderCaptor = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(orderCaptor.capture());
        Order savedOrder = orderCaptor.getValue();

        assertEquals(OrderStatus.FINISHED, savedOrder.getStatus());
    }

    @Test
    @DisplayName("Should update order status to CANCELLED on failed payment")
    void updateOrderStatus_onFailure_setsStatusToCancelled() {
        when(orderRepository.findById(testOrder.getId())).thenReturn(Optional.of(testOrder));

        orderService.updateOrderStatus(testOrder.getId(), false);

        ArgumentCaptor<Order> orderCaptor = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(orderCaptor.capture());
        Order savedOrder = orderCaptor.getValue();
        assertEquals(OrderStatus.CANCELLED, savedOrder.getStatus());
    }

    @Test
    @DisplayName("Should throw OrderNotFoundException when updating a non-existent order")
    void updateOrderStatus_whenOrderNotFound_throwsException() {
        UUID nonExistentId = UUID.randomUUID();
        when(orderRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(OrderNotFoundException.class, () -> {
            orderService.updateOrderStatus(nonExistentId, true);
        });

        verify(orderRepository, never()).save(any());
    }
}