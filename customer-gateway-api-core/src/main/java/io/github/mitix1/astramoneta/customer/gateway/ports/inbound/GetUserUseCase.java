package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.User;

import java.util.UUID;

public interface GetUserUseCase {
  User getById(UUID id);
}
