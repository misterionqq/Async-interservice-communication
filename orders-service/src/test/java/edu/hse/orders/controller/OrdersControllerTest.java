package edu.hse.orders.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.hse.orders.dto.CreateOrderRequestDto;
import edu.hse.orders.dto.OrderDto;
import edu.hse.orders.enums.OrderStatus;
import edu.hse.orders.service.OrderService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrdersController.class)
class OrdersControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private OrderService orderService;

    @Test
    @DisplayName("POST /api/orders should create an order and return 201 Created")
    void createOrder_shouldReturnCreatedOrder() throws Exception {
        CreateOrderRequestDto requestDto = new CreateOrderRequestDto(123L, BigDecimal.TEN, "Test");
        OrderDto responseDto = new OrderDto(UUID.randomUUID(), 123L, BigDecimal.TEN, "Test", OrderStatus.NEW);

        when(orderService.createOrder(any(CreateOrderRequestDto.class))).thenReturn(responseDto);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("NEW"))
                .andExpect(jsonPath("$.userId").value(123L));
    }

    @Test
    @DisplayName("GET /api/orders should return a list of orders for a user")
    void getOrders_shouldReturnOrderList() throws Exception {
        OrderDto orderDto = new OrderDto(UUID.randomUUID(), 123L, BigDecimal.TEN, "Test", OrderStatus.FINISHED);
        when(orderService.getOrdersByUserId(anyLong())).thenReturn(Collections.singletonList(orderDto));

        mockMvc.perform(get("/api/orders").param("userId", "123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(orderDto.id().toString()));
    }

    @Test
    @DisplayName("GET /api/orders/{id} should return a single order")
    void getOrderById_shouldReturnSingleOrder() throws Exception {
        UUID orderId = UUID.randomUUID();
        OrderDto orderDto = new OrderDto(orderId, 123L, BigDecimal.TEN, "Test", OrderStatus.FINISHED);
        when(orderService.getOrderById(orderId)).thenReturn(orderDto);

        mockMvc.perform(get("/api/orders/{id}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(orderId.toString()));
    }
}