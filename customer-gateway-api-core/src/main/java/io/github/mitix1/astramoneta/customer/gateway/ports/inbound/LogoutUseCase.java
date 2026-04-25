package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import java.util.UUID;

public interface LogoutUseCase {
  void logout(UUID userId);
}
