
package com.banking.controller;

import com.banking.dto.TransactionResponse;
import com.banking.service.TransactionService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/history/{accountNumber}")
    public ResponseEntity<List<TransactionResponse>> getTransactionHistory(
            @PathVariable String accountNumber) {

        List<TransactionResponse> transactions =
                transactionService.getTransactionHistory(accountNumber);

        return ResponseEntity.ok(transactions);
    }
}
