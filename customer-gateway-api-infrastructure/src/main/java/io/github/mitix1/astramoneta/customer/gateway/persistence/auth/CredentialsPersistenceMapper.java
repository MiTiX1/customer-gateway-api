package io.github.mitix1.astramoneta.customer.gateway.persistence.auth;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Credentials;

public class CredentialsPersistenceMapper {

  private CredentialsPersistenceMapper() {}

  public static CredentialsEntity toEntity(Credentials credentials) {
    return CredentialsEntity.builder()
        .id(credentials.getId())
        .userId(credentials.getUserId())
        .passwordHash(credentials.getPasswordHash())
        .createdAt(credentials.getCreatedAt())
        .build();
  }

  public static Credentials toDomain(CredentialsEntity entity) {
    return Credentials.rehydrate(
        entity.getId(),
        entity.getUserId(),
        entity.getPasswordHash(),
        entity.getCreatedAt()
    );
  }
}
