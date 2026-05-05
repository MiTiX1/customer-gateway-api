package io.github.mitix1.astramoneta.customer.gateway.persistence.accounts;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.AccountRepository;
import io.github.mitix1.astramoneta.domains.AccountCurrency;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AccountPersistenceAdapter implements AccountRepository {

  private final AccountJpaRepository jpaRepository;

  @Override
  public Account save(Account account) {
    AccountEntity entity = AccountPersistenceMapper.toEntity(account);
    return AccountPersistenceMapper.toDomain(jpaRepository.save(entity));
  }

  @Override
  public Optional<Account> findById(UUID id) {
    return jpaRepository.findById(id)
        .map(AccountPersistenceMapper::toDomain);
  }

  @Override
  public List<Account> findByUserId(UUID userId) {
    return jpaRepository.findByUserId(userId)
        .stream()
        .map(AccountPersistenceMapper::toDomain)
        .toList();
  }

  @Override
  public boolean existsByUserIdAndCurrency(UUID userId, AccountCurrency currency) {
    return jpaRepository.existsByUserIdAndCurrency(userId, currency);
  }
}
