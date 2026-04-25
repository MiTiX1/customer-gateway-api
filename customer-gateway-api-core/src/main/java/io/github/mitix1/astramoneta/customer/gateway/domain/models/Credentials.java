package io.github.mitix1.astramoneta.customer.gateway.domain.models;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder(access = AccessLevel.PACKAGE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Credentials {

  private final UUID id;
  private final UUID userId;
  private final String passwordHash;
  private final Instant createdAt;

  public static Credentials create(UUID userId, String passwordHash) {
    return Credentials.builder()
        .id(UUID.randomUUID())
        .userId(userId)
        .passwordHash(passwordHash)
        .createdAt(Instant.now())
        .build();
  }

  public static Credentials rehydrate(
      UUID id,
      UUID userId,
      String passwordHash,
      Instant createdAt
  ) {
    return Credentials.builder()
        .id(id)
        .userId(userId)
        .passwordHash(passwordHash)
        .createdAt(createdAt)
        .build();
  }
}
