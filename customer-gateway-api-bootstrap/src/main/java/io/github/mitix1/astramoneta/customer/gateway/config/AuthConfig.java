package io.github.mitix1.astramoneta.customer.gateway.config;

import io.github.mitix1.astramoneta.customer.gateway.application.services.AuthService;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AuthConfig {

  @Bean
  public AuthService authService(
      UserRepository userRepository,
      CredentialsRepository credentialsRepository,
      TokenRepository tokenRepository,
      PasswordEncoder passwordEncoder,
      TokenProvider tokenProvider
  ) {
    return new AuthService(
        userRepository,
        credentialsRepository,
        tokenRepository,
        passwordEncoder,
        tokenProvider
    );
  }
}
