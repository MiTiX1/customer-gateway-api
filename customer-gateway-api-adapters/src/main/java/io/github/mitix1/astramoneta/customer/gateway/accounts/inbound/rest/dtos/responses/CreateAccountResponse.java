package io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.responses;

import java.time.Instant;
import java.util.UUID;

public record CreateAccountResponse(
    UUID id,
    UUID userId,
    String name,
    String currency,
    Instant createdAt
) {}
