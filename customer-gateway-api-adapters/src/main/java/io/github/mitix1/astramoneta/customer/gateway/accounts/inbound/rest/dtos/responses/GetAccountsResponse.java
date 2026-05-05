package io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.responses;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record GetAccountsResponse(
    UUID id,
    UUID userId,
    String name,
    String currency,
    BigDecimal balance,
    Instant createdAt
) {}
