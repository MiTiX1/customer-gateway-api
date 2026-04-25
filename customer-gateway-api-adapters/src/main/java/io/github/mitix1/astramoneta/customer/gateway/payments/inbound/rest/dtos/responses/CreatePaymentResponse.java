package io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.dtos.responses;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record CreatePaymentResponse(
        UUID id,
        BigDecimal amount,
        String currency,
        UUID senderId,
        UUID recipientId,
        String description,
        String status,
        Instant createdAt
) {}
