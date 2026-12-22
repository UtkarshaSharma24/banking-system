
package com.banking.controller;

import com.banking.dto.AccountRequest;
import com.banking.dto.AccountResponse;
import com.banking.service.AccountService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.banking.dto.DepositRequest;
import java.util.List;

import com.banking.dto.WithdrawRequest;

import com.banking.dto.TransferRequest;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/create")
    public ResponseEntity<AccountResponse> createAccount(
            @Valid @RequestBody AccountRequest request) {

        AccountResponse response =
                accountService.createAccount(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/my-accounts")
public ResponseEntity<List<AccountResponse>> getMyAccounts() {

    List<AccountResponse> accounts =
            accountService.getMyAccounts();

    return ResponseEntity.ok(accounts);
}

@PostMapping("/deposit")
public ResponseEntity<String> depositMoney(
        @Valid @RequestBody DepositRequest request) {

    String response = accountService.depositMoney(
            request.getAccountNumber(),
            request.getAmount()
    );

    return ResponseEntity.ok(response);
}


@PostMapping("/withdraw")
public ResponseEntity<String> withdrawMoney(
        @Valid @RequestBody WithdrawRequest request) {

    String response = accountService.withdrawMoney(
            request.getAccountNumber(),
            request.getAmount()
    );

    return ResponseEntity.ok(response);
}


@PostMapping("/transfer")
public ResponseEntity<String> transferMoney(
        @Valid @RequestBody TransferRequest request) {

    String response = accountService.transferMoney(
            request.getSenderAccountNumber(),
            request.getReceiverAccountNumber(),
            request.getAmount()
    );

    return ResponseEntity.ok(response);
}

}
