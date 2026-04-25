package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreateUserCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.User;

public interface CreateUserUseCase {
  User create(CreateUserCommand command);
}
