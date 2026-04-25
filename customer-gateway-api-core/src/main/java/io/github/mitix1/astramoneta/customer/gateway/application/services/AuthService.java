package io.github.mitix1.astramoneta.customer.gateway.application.services;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.LoginCommand;
import io.github.mitix1.astramoneta.customer.gateway.application.commands.RegisterCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.DuplicateEmailException;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.InvalidCredentialsException;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.InvalidTokenException;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.AuthTokens;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Credentials;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.User;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.LoginUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.LogoutUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.RefreshTokenUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.RegisterUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.*;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class AuthService implements RegisterUseCase, LoginUseCase, RefreshTokenUseCase, LogoutUseCase {

  private final UserRepository userRepository;
  private final CredentialsRepository credentialsRepository;
  private final TokenRepository tokenRepository;
  private final PasswordEncoder passwordEncoder;
  private final TokenProvider tokenProvider;

  @Override
  public AuthTokens register(RegisterCommand command) {
    if (userRepository.existsByEmail(command.email())) {
      throw new DuplicateEmailException(command.email());
    }

    User user = User.create(
        command.firstName(),
        command.lastName(),
        command.email(),
        command.phoneNumber()
    );
    User savedUser = userRepository.save(user);

    String passwordHash = passwordEncoder.encode(command.password());
    Credentials credentials = Credentials.create(savedUser.getId(), passwordHash);
    credentialsRepository.save(credentials);

    return generateAndStoreTokens(savedUser.getId(), savedUser.getEmail());
  }

  @Override
  public AuthTokens login(LoginCommand command) {
    Credentials credentials = credentialsRepository.findByUserEmail(command.email())
        .orElseThrow(InvalidCredentialsException::new);

    if (!passwordEncoder.matches(command.password(), credentials.getPasswordHash())) {
      throw new InvalidCredentialsException();
    }

    User user = userRepository.findById(credentials.getUserId())
        .orElseThrow(InvalidCredentialsException::new);

    return generateAndStoreTokens(user.getId(), user.getEmail());
  }

  @Override
  public AuthTokens refresh(String refreshToken) {
    if (!tokenProvider.isTokenValid(refreshToken)) {
      throw new InvalidTokenException();
    }

    UUID userId = tokenProvider.extractUserId(refreshToken);

    String storedToken = tokenRepository.findRefreshToken(userId)
        .orElseThrow(InvalidTokenException::new);

    if (!storedToken.equals(refreshToken)) {
      tokenRepository.deleteRefreshToken(userId);
      throw new InvalidTokenException();
    }

    User user = userRepository.findById(userId)
        .orElseThrow(InvalidTokenException::new);

    tokenRepository.deleteRefreshToken(userId);

    return generateAndStoreTokens(user.getId(), user.getEmail());
  }

  @Override
  public void logout(UUID userId) {
    tokenRepository.deleteRefreshToken(userId);
  }

  private AuthTokens generateAndStoreTokens(UUID userId, String email) {
    String accessToken = tokenProvider.generateAccessToken(userId, email);
    String refreshToken = tokenProvider.generateRefreshToken(userId);
    tokenRepository.saveRefreshToken(userId, refreshToken);
    return new AuthTokens(accessToken, refreshToken);
  }
}
