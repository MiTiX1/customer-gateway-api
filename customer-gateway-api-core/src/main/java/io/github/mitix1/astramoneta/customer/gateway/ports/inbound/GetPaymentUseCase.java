package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;

import java.util.UUID;

public interface GetPaymentUseCase {
    Payment getById(UUID id);
}
