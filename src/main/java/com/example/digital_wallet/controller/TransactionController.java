package com.example.digital_wallet.controller;

import com.example.digital_wallet.domain.Transaction;
import com.example.digital_wallet.dto.TransactionRequest;
import com.example.digital_wallet.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/deposit")
    public ResponseEntity<Transaction> deposit(@Valid @RequestBody TransactionRequest request) {
        Transaction transaction = transactionService.processDeposit(request);
        return new ResponseEntity<>(transaction, HttpStatus.CREATED);
    }

    @PostMapping("/expense")
    public ResponseEntity<Transaction> expense(@Valid @RequestBody TransactionRequest request) {
        Transaction transaction = transactionService.processExpense(request);
        return new ResponseEntity<>(transaction, HttpStatus.CREATED);
    }

    @GetMapping("/wallet/{walletId}")
    public ResponseEntity<List<Transaction>> getTransactionHistory(@PathVariable Long walletId) {
        List<Transaction> transactions = transactionService.getTransactionHistory(walletId);
        return ResponseEntity.ok(transactions);
    }
}
