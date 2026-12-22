
package com.banking.service;

import com.banking.dto.CustomerRegistrationRequest;
import com.banking.dto.CustomerLoginRequest;
import com.banking.dto.AuthResponse;
import com.banking.entity.Customer;
import com.banking.repository.CustomerRepository;
import com.banking.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public CustomerService(
            CustomerRepository customerRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String registerCustomer(CustomerRegistrationRequest request) {

        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        if (customerRepository.existsByMobileNumber(request.getMobileNumber())) {
            throw new RuntimeException("Mobile number already registered");
        }

        Customer customer = new Customer();

        customer.setFullName(request.getFullName());
        customer.setEmail(request.getEmail());
        customer.setMobileNumber(request.getMobileNumber());

        String encodedPassword =
                passwordEncoder.encode(request.getPassword());

        customer.setPassword(encodedPassword);

        customerRepository.save(customer);

        return "Customer registered successfully";
    }

    public AuthResponse loginCustomer(CustomerLoginRequest request) {

        Customer customer = customerRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new BadCredentialsException(
                                "Invalid email or password"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                customer.getPassword())) {

            throw new BadCredentialsException(
                    "Invalid email or password");
        }

        if (!"ACTIVE".equals(customer.getAccountStatus())) {
            throw new RuntimeException("Account is not active");
        }

        String token = jwtService.generateToken(customer.getEmail());

        return new AuthResponse(
                "Login successful",
                token,
                customer.getEmail()
        );
    }
}
