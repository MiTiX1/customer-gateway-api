package io.github.mitix1.astramoneta.customer.gateway.domain.models;

import io.github.mitix1.astramoneta.domains.AccountCurrency;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder(access = AccessLevel.PACKAGE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Account {

  private final UUID id;
  private final UUID userId;
  private final String name;
  private final AccountCurrency currency;
  private final Instant createdAt;

  public static Account create(UUID userId, String name, AccountCurrency currency) {
    return Account.builder()
        .id(UUID.randomUUID())
        .userId(userId)
        .name(name)
        .currency(currency)
        .createdAt(Instant.now())
        .build();
  }

  public static Account rehydrate(
      UUID id,
      UUID userId,
      String name,
      AccountCurrency currency,
      Instant createdAt
  ) {
    return Account.builder()
        .id(id)
        .userId(userId)
        .name(name)
        .currency(currency)
        .createdAt(createdAt)
        .build();
  }
}
