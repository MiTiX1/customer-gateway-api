package io.github.mitix1.astramoneta.customer.gateway.ports.outbound;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;
import io.github.mitix1.astramoneta.domains.AccountCurrency;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {
  Account save(Account account);
  Optional<Account> findById(UUID id);
  List<Account> findByUserId(UUID userId);
  boolean existsByUserIdAndCurrency(UUID userId, AccountCurrency currency);
}