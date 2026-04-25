package io.github.mitix1.astramoneta.customer.gateway.persistence.auth;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Credentials;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.CredentialsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CredentialsPersistenceAdapter implements CredentialsRepository {

  private final CredentialsJpaRepository jpaRepository;

  @Override
  public Credentials save(Credentials credentials) {
    CredentialsEntity entity = CredentialsPersistenceMapper.toEntity(credentials);
    CredentialsEntity saved = jpaRepository.save(entity);
    return CredentialsPersistenceMapper.toDomain(saved);
  }

  @Override
  public Optional<Credentials> findByUserId(UUID userId) {
    return jpaRepository.findByUserId(userId)
        .map(CredentialsPersistenceMapper::toDomain);
  }

  @Override
  public Optional<Credentials> findByUserEmail(String email) {
    return jpaRepository.findByUserEmail(email)
        .map(CredentialsPersistenceMapper::toDomain);
  }
}
