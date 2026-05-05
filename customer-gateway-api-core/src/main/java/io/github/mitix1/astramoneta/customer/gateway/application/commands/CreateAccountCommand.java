package io.github.mitix1.astramoneta.customer.gateway.application.commands;

import io.github.mitix1.astramoneta.domains.AccountCurrency;

import java.util.UUID;

public record CreateAccountCommand(
    UUID userId,
    String name,
    AccountCurrency currency
) {}
