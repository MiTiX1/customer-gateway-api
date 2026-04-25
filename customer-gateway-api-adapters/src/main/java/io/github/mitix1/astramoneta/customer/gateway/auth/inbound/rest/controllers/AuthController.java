package io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.controllers;

import io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.dtos.requests.LoginRequest;
import io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.dtos.requests.RefreshTokenRequest;
import io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.dtos.requests.RegisterRequest;
import io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.dtos.responses.AuthResponse;
import io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.mappers.AuthRestMapper;
import io.github.mitix1.astramoneta.customer.gateway.shared.inbound.rest.security.AuthenticatedUserProvider;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.AuthTokens;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.LoginUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.LogoutUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.RefreshTokenUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.RegisterUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

  private final RegisterUseCase registerUseCase;
  private final LoginUseCase loginUseCase;
  private final RefreshTokenUseCase refreshTokenUseCase;
  private final LogoutUseCase logoutUseCase;
  private final AuthenticatedUserProvider authenticatedUserProvider;

  @PostMapping("/register")
  public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
    AuthTokens tokens = registerUseCase.register(AuthRestMapper.toCommand(request));
    return ResponseEntity.status(HttpStatus.CREATED).body(AuthRestMapper.toResponse(tokens));
  }

  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
    AuthTokens tokens = loginUseCase.login(AuthRestMapper.toCommand(request));
    return ResponseEntity.ok(AuthRestMapper.toResponse(tokens));
  }

  @PostMapping("/refresh")
  public ResponseEntity<AuthResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
    AuthTokens tokens = refreshTokenUseCase.refresh(request.refreshToken());
    return ResponseEntity.ok(AuthRestMapper.toResponse(tokens));
  }

  @PostMapping("/logout")
  public ResponseEntity<Void> logout() {
    UUID userId = authenticatedUserProvider.getCurrentUserId();
    logoutUseCase.logout(userId);
    return ResponseEntity.noContent().build();
  }
}
