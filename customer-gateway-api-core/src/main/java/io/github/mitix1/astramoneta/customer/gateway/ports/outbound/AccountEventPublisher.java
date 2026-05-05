package io.github.mitix1.astramoneta.customer.gateway.ports.outbound;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;

public interface AccountEventPublisher {
  void publishAccountCreated(Account account);
}
