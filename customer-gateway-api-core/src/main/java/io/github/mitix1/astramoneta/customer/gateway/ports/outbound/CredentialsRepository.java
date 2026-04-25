package io.github.mitix1.astramoneta.customer.gateway.ports.outbound;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Credentials;

import java.util.Optional;
import java.util.UUID;

public interface CredentialsRepository {
  Credentials save(Credentials credentials);
  Optional<Credentials> findByUserId(UUID userId);
  Optional<Credentials> findByUserEmail(String email);
}
