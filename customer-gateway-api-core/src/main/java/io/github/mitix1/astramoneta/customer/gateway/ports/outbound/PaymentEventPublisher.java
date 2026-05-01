package io.github.mitix1.astramoneta.customer.gateway.ports.outbound;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;

public interface PaymentEventPublisher {
  void publishPaymentCreated(Payment payment);
}
