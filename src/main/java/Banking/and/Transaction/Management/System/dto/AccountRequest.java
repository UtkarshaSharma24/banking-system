
package com.banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class AccountRequest {

    @NotBlank(message = "Account type is required")
    @Pattern(
        regexp = "SAVINGS|CURRENT",
        message = "Account type must be SAVINGS or CURRENT"
    )
    private String accountType;

    public AccountRequest() {
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
