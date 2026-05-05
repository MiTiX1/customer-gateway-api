package io.github.mitix1.astramoneta.customer.gateway.persistence.accounts;

import io.github.mitix1.astramoneta.domains.AccountCurrency;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AccountJpaRepository extends JpaRepository<AccountEntity, UUID> {
  List<AccountEntity> findByUserId(UUID userId);
  boolean existsByUserIdAndCurrency(UUID userId, AccountCurrency currency);
}
