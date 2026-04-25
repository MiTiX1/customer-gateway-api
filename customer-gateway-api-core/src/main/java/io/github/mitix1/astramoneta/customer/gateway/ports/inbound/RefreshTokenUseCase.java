package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.AuthTokens;

public interface RefreshTokenUseCase {
  AuthTokens refresh(String refreshToken);
}
