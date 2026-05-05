package io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.requests;

import io.github.mitix1.astramoneta.domains.AccountCurrency;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateAccountRequest(

    @NotBlank(message = "Account name is required")
    @Size(max = 255, message = "Account name cannot exceed 255 characters")
    String name,

    @NotNull(message = "Currency is required")
    AccountCurrency currency
) {}
