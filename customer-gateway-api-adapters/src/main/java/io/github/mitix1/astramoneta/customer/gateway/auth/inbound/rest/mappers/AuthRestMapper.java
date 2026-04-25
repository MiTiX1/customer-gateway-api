package io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.mappers;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.LoginCommand;
import io.github.mitix1.astramoneta.customer.gateway.application.commands.RegisterCommand;
import io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.dtos.requests.LoginRequest;
import io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.dtos.requests.RegisterRequest;
import io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.dtos.responses.AuthResponse;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.AuthTokens;

public class AuthRestMapper {

  private AuthRestMapper() {}

  public static RegisterCommand toCommand(RegisterRequest request) {
    return new RegisterCommand(
        request.firstName(),
        request.lastName(),
        request.email(),
        request.phoneNumber(),
        request.password()
    );
  }

  public static LoginCommand toCommand(LoginRequest request) {
    return new LoginCommand(
        request.email(),
        request.password()
    );
  }

  public static AuthResponse toResponse(AuthTokens tokens) {
    return new AuthResponse(
        tokens.accessToken(),
        tokens.refreshToken()
    );
  }
}
