package edu.hse.payments.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.hse.payments.dto.CreateAccountRequestDto;
import edu.hse.payments.dto.TopUpRequestDto;
import edu.hse.payments.service.PaymentsService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(PaymentsController.class)
class PaymentsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PaymentsService paymentsService;

    @Test
    @DisplayName("POST /api/payments/accounts should return 201 Created")
    void createAccount_shouldReturnCreated() throws Exception {
        CreateAccountRequestDto requestDto = new CreateAccountRequestDto(123L);

        mockMvc.perform(post("/api/payments/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated());

        verify(paymentsService, times(1)).createAccount(123L);
    }

    @Test
    @DisplayName("POST /api/payments/accounts/topup should return 200 OK")
    void topUpAccount_shouldReturnOk() throws Exception {
        TopUpRequestDto requestDto = new TopUpRequestDto(123L, new BigDecimal("100.00"));

        mockMvc.perform(post("/api/payments/accounts/topup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk());

        verify(paymentsService, times(1)).topUpAccount(123L, new BigDecimal("100.00"));
    }

    @Test
    @DisplayName("GET /api/payments/accounts/balance should return 200 OK")
    void getBalance_shouldReturnOk() throws Exception {
        long userId = 123L;

        mockMvc.perform(get("/api/payments/accounts/balance")
                        .param("userId", String.valueOf(userId)))
                .andExpect(status().isOk());

        verify(paymentsService, times(1)).getBalance(userId);
    }
}