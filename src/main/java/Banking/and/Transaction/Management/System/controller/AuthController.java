
package com.banking.controller;

import com.banking.dto.CustomerLoginRequest;
import com.banking.dto.AuthResponse;
import com.banking.service.CustomerService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final CustomerService customerService;

    public AuthController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginCustomer(
            @Valid @RequestBody CustomerLoginRequest request) {

        AuthResponse response =
                customerService.loginCustomer(request);

        return ResponseEntity.ok(response);
    }
}
