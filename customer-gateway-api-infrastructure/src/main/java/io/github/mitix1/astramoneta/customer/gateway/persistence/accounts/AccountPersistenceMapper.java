package io.github.mitix1.astramoneta.customer.gateway.persistence.accounts;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;

public class AccountPersistenceMapper {

  private AccountPersistenceMapper() {}

  public static AccountEntity toEntity(Account account) {
    return AccountEntity.builder()
        .id(account.getId())
        .userId(account.getUserId())
        .name(account.getName())
        .currency(account.getCurrency())
        .createdAt(account.getCreatedAt())
        .build();
  }

  public static Account toDomain(AccountEntity entity) {
    return Account.rehydrate(
        entity.getId(),
        entity.getUserId(),
        entity.getName(),
        entity.getCurrency(),
        entity.getCreatedAt()
    );
  }
}
