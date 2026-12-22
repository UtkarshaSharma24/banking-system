
package com.banking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountResponse {

    private String message;
    private String accountNumber;
    private String accountType;
    private BigDecimal balance;
    private String accountStatus;
    private LocalDateTime createdAt;

    public AccountResponse() {
    }

    public AccountResponse(
            String message,
            String accountNumber,
            String accountType,
            BigDecimal balance,
            String accountStatus,
            LocalDateTime createdAt) {

        this.message = message;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.accountStatus = accountStatus;
        this.createdAt = createdAt;
    }

    public String getMessage() {
        return message;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
