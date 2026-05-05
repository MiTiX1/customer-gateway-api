package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreateAccountCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;

public interface CreateAccountUseCase {
  Account create(CreateAccountCommand command);
}
