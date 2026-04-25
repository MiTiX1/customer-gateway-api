package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.RegisterCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.AuthTokens;

public interface RegisterUseCase {
  AuthTokens register(RegisterCommand command);
}
