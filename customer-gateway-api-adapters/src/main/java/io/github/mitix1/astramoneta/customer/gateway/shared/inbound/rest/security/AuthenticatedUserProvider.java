package io.github.mitix1.astramoneta.customer.gateway.shared.inbound.rest.security;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AuthenticatedUserProvider {

  public UUID getCurrentUserId() {
    return UUID.fromString(
        (String) SecurityContextHolder.getContext()
            .getAuthentication()
            .getPrincipal()
    );
  }
}