package io.github.mitix1.astramoneta.customer.gateway.config;

import io.github.mitix1.astramoneta.customer.gateway.application.services.AccountService;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.AccountEventPublisher;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.AccountRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AccountConfig {

  @Bean
  public AccountService accountService(
      AccountRepository accountRepository,
      AccountEventPublisher accountEventPublisher
  ) {
    return new AccountService(accountRepository, accountEventPublisher);
  }
}
