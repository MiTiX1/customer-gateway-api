package io.github.mitix1.astramoneta.customer.gateway.ports.outbound;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
  User save(User user);
  Optional<User> findById(UUID id);
  boolean existsByEmail(String email);
  boolean existsById(UUID id);
}
