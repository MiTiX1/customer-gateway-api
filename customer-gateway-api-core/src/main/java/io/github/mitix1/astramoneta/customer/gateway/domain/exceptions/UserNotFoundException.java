package io.github.mitix1.astramoneta.customer.gateway.domain.exceptions;

import java.util.UUID;

public class UserNotFoundException extends RuntimeException {

  public UserNotFoundException(UUID id) {
    super("User not found with id: " + id);
  }
}
