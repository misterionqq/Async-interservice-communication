package edu.hse.payments.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.hse.payments.entity.Account;
import edu.hse.payments.entity.InboxEvent;
import edu.hse.payments.entity.OutboxEvent;
import edu.hse.payments.exception.AccountAlreadyExistsException;
import edu.hse.payments.exception.AccountNotFoundException;
import edu.hse.payments.exception.InsufficientFundsException;
import edu.hse.payments.kafka.dto.PaymentRequestEvent;
import edu.hse.payments.kafka.dto.PaymentResultEvent;
import edu.hse.payments.repository.AccountRepository;
import edu.hse.payments.repository.InboxEventRepository;
import edu.hse.payments.repository.OutboxEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentsService {

    private static final String PAYMENT_RESULTS_TOPIC = "payments.payment-results";

    private final AccountRepository accountRepository;
    private final InboxEventRepository inboxEventRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final ObjectMapper objectMapper;

    @Transactional
    public void createAccount(long userId) {
        if (accountRepository.existsByUserId(userId)) {
            throw new AccountAlreadyExistsException("Account for user " + userId + " already exists.");
        }
        Account account = new Account();
        account.setUserId(userId);
        accountRepository.save(account);
        log.info("Created account for user {}", userId);
    }

    @Transactional
    public void topUpAccount(long userId, BigDecimal amount) {
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new AccountNotFoundException("Account for user " + userId + " not found."));
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
        log.info("Topped up account for user {} with amount {}", userId, amount);
    }

    public BigDecimal getBalance(long userId) {
        return accountRepository.findByUserId(userId)
                .map(Account::getBalance)
                .orElseThrow(() -> new AccountNotFoundException("Account for user " + userId + " not found."));
    }

    @Transactional
    public void processPaymentRequest(PaymentRequestEvent event) {
        if (isEventProcessed(event.eventId())) {
            log.warn("Event {} already processed, skipping.", event.eventId());
            return;
        }

        Optional<Account> accountOptional = accountRepository.findByUserId(event.userId());

        boolean paymentSuccess;
        String reason = "";

        if (accountOptional.isPresent()) {
            Account account = accountOptional.get();
            if (account.getBalance().compareTo(event.amount()) >= 0) {
                account.setBalance(account.getBalance().subtract(event.amount()));
                accountRepository.save(account);
                paymentSuccess = true;
                reason = "Payment successful";
                log.info("Payment successful for order {}. Debited {} from user {}", event.orderId(), event.amount(), event.userId());
            } else {
                paymentSuccess = false;
                reason = "Insufficient funds";
                log.warn("Payment failed for order {}: Insufficient funds for user {}", event.orderId(), event.userId());
            }
        } else {
            paymentSuccess = false;
            reason = "Account not found for user " + event.userId();
            log.warn("Payment failed for order {}: {}", event.orderId(), reason);
        }

        createOutboxEvent(event, paymentSuccess, reason);

        markEventAsProcessed(event.eventId());
    }

    private boolean isEventProcessed(UUID eventId) {
        try {
            InboxEvent inboxEvent = new InboxEvent();
            inboxEvent.setEventId(eventId);
            inboxEventRepository.saveAndFlush(inboxEvent);
            return false;
        } catch (DataIntegrityViolationException e) {
            return true;
        }
    }

    private void markEventAsProcessed(UUID eventId) {
        // Раньше здесь была логика
        }

    @SneakyThrows
    private void createOutboxEvent(PaymentRequestEvent request, boolean success, String reason) {
        PaymentResultEvent resultEvent = new PaymentResultEvent(
                UUID.randomUUID(),
                request.orderId(),
                request.userId(),
                success,
                reason
        );

        OutboxEvent outboxEvent = new OutboxEvent();
        outboxEvent.setTopic(PAYMENT_RESULTS_TOPIC);
        outboxEvent.setPayload(objectMapper.writeValueAsString(resultEvent));
        outboxEventRepository.save(outboxEvent);
    }
}