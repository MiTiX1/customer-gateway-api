package io.github.mitix1.astramoneta.customer.gateway.application.services;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreateAccountCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.AccountNotFoundException;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.DuplicateAccountCurrencyException;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.CreateAccountUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.GetAccountUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.GetAccountsUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.AccountEventPublisher;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.AccountRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class AccountService implements CreateAccountUseCase, GetAccountUseCase, GetAccountsUseCase {

  private final AccountRepository accountRepository;
  private final AccountEventPublisher accountEventPublisher;

  @Override
  public Account create(CreateAccountCommand command) {
    if (accountRepository.existsByUserIdAndCurrency(command.userId(), command.currency())) {
      throw new DuplicateAccountCurrencyException(command.currency().name());
    }

    Account account = Account.create(
        command.userId(),
        command.name(),
        command.currency()
    );

    Account savedAccount = accountRepository.save(account);
    accountEventPublisher.publishAccountCreated(savedAccount);
    return savedAccount;
  }

  @Override
  public Account getById(UUID id, UUID userId) {
    return accountRepository.findById(id)
        .filter(account -> account.getUserId().equals(userId))
        .orElseThrow(() -> new AccountNotFoundException(id));
  }

  @Override
  public List<Account> getByUserId(UUID userId) {
    return accountRepository.findByUserId(userId);
  }
}
