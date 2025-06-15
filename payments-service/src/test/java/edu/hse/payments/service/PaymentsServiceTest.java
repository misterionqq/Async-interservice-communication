package edu.hse.payments.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.hse.payments.entity.Account;
import edu.hse.payments.entity.InboxEvent;
import edu.hse.payments.entity.OutboxEvent;
import edu.hse.payments.exception.AccountAlreadyExistsException;
import edu.hse.payments.kafka.dto.PaymentRequestEvent;
import edu.hse.payments.repository.AccountRepository;
import edu.hse.payments.repository.InboxEventRepository;
import edu.hse.payments.repository.OutboxEventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class PaymentsServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private InboxEventRepository inboxEventRepository;

    @Mock
    private OutboxEventRepository outboxEventRepository;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private PaymentsService paymentsService;

    private Account testAccount;
    private PaymentRequestEvent paymentRequestEvent;

    @BeforeEach
    void setUp() {
        testAccount = new Account();
        testAccount.setUserId(123L);
        testAccount.setBalance(new BigDecimal("1000.00"));
        testAccount.setId(UUID.randomUUID());

        paymentRequestEvent = new PaymentRequestEvent(
                UUID.randomUUID(),
                UUID.randomUUID(),
                123L,
                new BigDecimal("150.00")
        );
    }

    @Test
    @DisplayName("Should create account if it does not exist")
    void createAccount_whenUserNotExists_createsAccount() {
        when(accountRepository.existsByUserId(123L)).thenReturn(false);

        paymentsService.createAccount(123L);

        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    @DisplayName("Should throw exception when creating an account that already exists")
    void createAccount_whenUserExists_throwsException() {
        when(accountRepository.existsByUserId(123L)).thenReturn(true);

        assertThrows(AccountAlreadyExistsException.class, () -> {
            paymentsService.createAccount(123L);
        });

        verify(accountRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should process payment successfully when funds are sufficient")
    void processPaymentRequest_whenSufficientFunds_succeeds() throws Exception {
        when(inboxEventRepository.saveAndFlush(any(InboxEvent.class))).thenReturn(null);
        when(accountRepository.findByUserId(123L)).thenReturn(Optional.of(testAccount));
        when(objectMapper.writeValueAsString(any())).thenReturn("{\"status\":\"success\"}");


        paymentsService.processPaymentRequest(paymentRequestEvent);

        ArgumentCaptor<Account> accountCaptor = ArgumentCaptor.forClass(Account.class);
        verify(accountRepository).save(accountCaptor.capture());
        Account savedAccount = accountCaptor.getValue();


        assertEquals(0, new BigDecimal("850.00").compareTo(savedAccount.getBalance()));
        verify(outboxEventRepository, times(1)).save(any(OutboxEvent.class));
    }

    @Test
    @DisplayName("Should fail payment when funds are insufficient")
    void processPaymentRequest_whenInsufficientFunds_fails() throws Exception {
        testAccount.setBalance(new BigDecimal("100.00"));
        when(inboxEventRepository.saveAndFlush(any(InboxEvent.class))).thenReturn(null);
        when(accountRepository.findByUserId(123L)).thenReturn(Optional.of(testAccount));
        when(objectMapper.writeValueAsString(any())).thenReturn("{\"status\":\"failure\"}");

        paymentsService.processPaymentRequest(paymentRequestEvent);

        verify(accountRepository, never()).save(any());
        verify(outboxEventRepository, times(1)).save(any(OutboxEvent.class));
    }

    @Test
    @DisplayName("Should fail payment when account is not found")
    void processPaymentRequest_whenAccountNotFound_fails() throws Exception {
        when(inboxEventRepository.saveAndFlush(any(InboxEvent.class))).thenReturn(null);
        when(accountRepository.findByUserId(123L)).thenReturn(Optional.empty());
        when(objectMapper.writeValueAsString(any())).thenReturn("{\"status\":\"failure\"}");

        paymentsService.processPaymentRequest(paymentRequestEvent);

        verify(accountRepository, never()).save(any());
        verify(outboxEventRepository, times(1)).save(any(OutboxEvent.class));
    }

    @Test
    @DisplayName("Should skip processing for a duplicate event")
    void processPaymentRequest_whenEventIsDuplicate_skipsProcessing() {
        when(inboxEventRepository.saveAndFlush(any(InboxEvent.class)))
                .thenThrow(new DataIntegrityViolationException("Duplicate key"));

        paymentsService.processPaymentRequest(paymentRequestEvent);

        verify(accountRepository, never()).findByUserId(anyLong());
        verify(outboxEventRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should top up account successfully")
    void topUpAccount_whenAccountExists_updatesBalance() {
        when(accountRepository.findByUserId(123L)).thenReturn(Optional.of(testAccount));
        BigDecimal topUpAmount = new BigDecimal("500.00");

        paymentsService.topUpAccount(123L, topUpAmount);

        ArgumentCaptor<Account> accountCaptor = ArgumentCaptor.forClass(Account.class);
        verify(accountRepository).save(accountCaptor.capture());
        Account savedAccount = accountCaptor.getValue();

        assertEquals(0, new BigDecimal("1500.00").compareTo(savedAccount.getBalance()));
    }

    @Test
    @DisplayName("Should return correct balance for existing user")
    void getBalance_whenAccountExists_returnsBalance() {
        when(accountRepository.findByUserId(123L)).thenReturn(Optional.of(testAccount));

        BigDecimal balance = paymentsService.getBalance(123L);

        assertNotNull(balance);
        assertEquals(0, testAccount.getBalance().compareTo(balance));
    }
}