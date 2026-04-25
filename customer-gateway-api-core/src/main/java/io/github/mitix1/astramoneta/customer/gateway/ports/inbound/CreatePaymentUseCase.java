package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreatePaymentCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;

public interface CreatePaymentUseCase {
  Payment create(CreatePaymentCommand command);
}
