package io.github.mitix1.astramoneta.customer.gateway.application.commands;

import java.math.BigDecimal;
import java.util.UUID;

public record CreatePaymentCommand(
        BigDecimal amount,
        String currency,
        UUID senderId,
        UUID recipientId,
        String description
) {}
