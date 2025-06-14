package edu.hse.payments.controller;

import edu.hse.payments.dto.AccountBalanceDto;
import edu.hse.payments.dto.CreateAccountRequestDto;
import edu.hse.payments.dto.TopUpRequestDto;
import edu.hse.payments.service.PaymentsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentsController {

    private final PaymentsService paymentsService;

    @PostMapping("/accounts")
    public ResponseEntity<Void> createAccount(@RequestBody CreateAccountRequestDto request) {
        paymentsService.createAccount(request.userId());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/accounts/topup")
    public ResponseEntity<Void> topUpAccount(@RequestBody TopUpRequestDto request) {
        paymentsService.topUpAccount(request.userId(), request.amount());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/accounts/balance")
    public ResponseEntity<AccountBalanceDto> getBalance(@RequestParam long userId) {
        var balance = paymentsService.getBalance(userId);
        return ResponseEntity.ok(new AccountBalanceDto(userId, balance));
    }
}