package io.github.mitix1.astramoneta.customer.gateway.ports.outbound;

import io.github.mitix1.astramoneta.customer.gateway.application.queries.PaymentPage;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;

import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository {
  Payment save(Payment payment);
  Optional<Payment> findById(UUID id);
  PaymentPage findBySenderId(UUID senderId, int page, int size);
  PaymentPage findByRecipientId(UUID recipientId, int page, int size);
  PaymentPage findBySenderIdOrRecipientId(UUID userId, int page, int size);
}
