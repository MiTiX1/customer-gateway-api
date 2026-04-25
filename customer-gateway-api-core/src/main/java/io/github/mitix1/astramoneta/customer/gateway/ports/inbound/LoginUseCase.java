package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.LoginCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.AuthTokens;

public interface LoginUseCase {
  AuthTokens login(LoginCommand command);
}
