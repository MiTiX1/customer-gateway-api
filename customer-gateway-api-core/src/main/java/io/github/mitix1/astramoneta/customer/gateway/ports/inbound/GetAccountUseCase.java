package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;

import java.util.UUID;

public interface GetAccountUseCase {
  Account getById(UUID id, UUID userId);
}
