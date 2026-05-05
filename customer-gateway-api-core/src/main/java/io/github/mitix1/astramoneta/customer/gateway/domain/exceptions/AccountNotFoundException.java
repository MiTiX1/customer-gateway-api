package io.github.mitix1.astramoneta.customer.gateway.domain.exceptions;

import java.util.UUID;

public class AccountNotFoundException extends RuntimeException {
  public AccountNotFoundException(UUID id) {
    super("Account not found with id: " + id);
  }
}
