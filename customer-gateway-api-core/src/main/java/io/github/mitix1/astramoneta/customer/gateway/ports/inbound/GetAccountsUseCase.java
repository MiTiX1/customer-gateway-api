package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;

import java.util.List;
import java.util.UUID;

public interface GetAccountsUseCase {
  List<Account> getByUserId(UUID userId);
}
