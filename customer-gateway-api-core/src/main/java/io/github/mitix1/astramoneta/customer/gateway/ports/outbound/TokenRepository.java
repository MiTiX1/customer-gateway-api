package io.github.mitix1.astramoneta.customer.gateway.ports.outbound;

import java.util.Optional;
import java.util.UUID;

public interface TokenRepository {
  void saveRefreshToken(UUID userId, String refreshToken);
  Optional<String> findRefreshToken(UUID userId);
  void deleteRefreshToken(UUID userId);
}
