
package com.banking.service;

import com.banking.dto.AccountRequest;
import com.banking.dto.AccountResponse;
import com.banking.entity.Account;
import com.banking.entity.Customer;
import com.banking.entity.Transaction;
import com.banking.exception.ResourceNotFoundException;
import com.banking.exception.UnauthorizedAccessException;
import com.banking.repository.AccountRepository;
import com.banking.repository.CustomerRepository;
import com.banking.repository.TransactionRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;
    private final SecureRandom secureRandom = new SecureRandom();

    public AccountService(
            AccountRepository accountRepository,
            CustomerRepository customerRepository,
            TransactionRepository transactionRepository) {

        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public AccountResponse createAccount(AccountRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Customer customer = customerRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        String accountNumber;

        do {
            accountNumber = "100" +
                    String.format("%09d", secureRandom.nextInt(1_000_000_000));
        } while (accountRepository.existsByAccountNumber(accountNumber));

        Account account = new Account();

        account.setAccountNumber(accountNumber);
        account.setAccountHolder(customer.getFullName());
        account.setAccountType(request.getAccountType());
        account.setBalance(BigDecimal.ZERO);
        account.setAccountStatus("ACTIVE");
        account.setCustomer(customer);

        Account savedAccount = accountRepository.save(account);

        return new AccountResponse(
                "Account created successfully",
                savedAccount.getAccountNumber(),
                savedAccount.getAccountType(),
                savedAccount.getBalance(),
                savedAccount.getAccountStatus(),
                savedAccount.getCreatedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> getMyAccounts() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Customer customer = customerRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        return accountRepository.findByCustomer(customer)
                .stream()
                .map(account -> new AccountResponse(
                        "Account fetched successfully",
                        account.getAccountNumber(),
                        account.getAccountType(),
                        account.getBalance(),
                        account.getAccountStatus(),
                        account.getCreatedAt()
                ))
                .toList();
    }

    @Transactional
    public String depositMoney(
            String accountNumber,
            BigDecimal amount) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Customer customer = customerRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        if (!account.getCustomer().getCustomerId()
                .equals(customer.getCustomerId())) {
            throw new UnauthorizedAccessException(
                    "You cannot access this account");
        }

        if (!"ACTIVE".equals(account.getAccountStatus())) {
            throw new RuntimeException("Account is not active");
        }

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException(
                    "Deposit amount must be greater than zero");
        }

        account.setBalance(account.getBalance().add(amount));

        accountRepository.save(account);

        Transaction transaction = new Transaction();

        transaction.setTransactionType("DEPOSIT");
        transaction.setAmount(amount);
        transaction.setTransactionStatus("SUCCESS");
        transaction.setAccount(account);

        transactionRepository.save(transaction);

        return "Money deposited successfully";
    }

    @Transactional
    public String withdrawMoney(
            String accountNumber,
            BigDecimal amount) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Customer customer = customerRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        if (!account.getCustomer().getCustomerId()
                .equals(customer.getCustomerId())) {
            throw new UnauthorizedAccessException(
                    "You cannot access this account");
        }

        if (!"ACTIVE".equals(account.getAccountStatus())) {
            throw new RuntimeException("Account is not active");
        }

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException(
                    "Withdrawal amount must be greater than zero");
        }

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        accountRepository.save(account);

        Transaction transaction = new Transaction();

        transaction.setTransactionType("WITHDRAWAL");
        transaction.setAmount(amount);
        transaction.setTransactionStatus("SUCCESS");
        transaction.setAccount(account);

        transactionRepository.save(transaction);

        return "Money withdrawn successfully";
    }

    @Transactional
    public String transferMoney(
            String senderAccountNumber,
            String receiverAccountNumber,
            BigDecimal amount) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Customer customer = customerRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        Account senderAccount = accountRepository
                .findByAccountNumber(senderAccountNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sender account not found"));

        Account receiverAccount = accountRepository
                .findByAccountNumber(receiverAccountNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Receiver account not found"));

        if (!senderAccount.getCustomer().getCustomerId()
                .equals(customer.getCustomerId())) {
            throw new UnauthorizedAccessException(
                    "You cannot access sender account");
        }

        if (senderAccountNumber.equals(receiverAccountNumber)) {
            throw new RuntimeException(
                    "Cannot transfer to the same account");
        }

        if (!"ACTIVE".equals(senderAccount.getAccountStatus()) ||
                !"ACTIVE".equals(receiverAccount.getAccountStatus())) {
            throw new RuntimeException("Both accounts must be active");
        }

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException(
                    "Transfer amount must be greater than zero");
        }

        if (senderAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        senderAccount.setBalance(
                senderAccount.getBalance().subtract(amount));

        receiverAccount.setBalance(
                receiverAccount.getBalance().add(amount));

        accountRepository.save(senderAccount);
        accountRepository.save(receiverAccount);

        Transaction debitTransaction = new Transaction();
        debitTransaction.setTransactionType("TRANSFER_DEBIT");
        debitTransaction.setAmount(amount);
        debitTransaction.setTransactionStatus("SUCCESS");
        debitTransaction.setAccount(senderAccount);

        transactionRepository.save(debitTransaction);

        Transaction creditTransaction = new Transaction();
        creditTransaction.setTransactionType("TRANSFER_CREDIT");
        creditTransaction.setAmount(amount);
        creditTransaction.setTransactionStatus("SUCCESS");
        creditTransaction.setAccount(receiverAccount);

        transactionRepository.save(creditTransaction);

        return "Money transferred successfully";
    }
}
