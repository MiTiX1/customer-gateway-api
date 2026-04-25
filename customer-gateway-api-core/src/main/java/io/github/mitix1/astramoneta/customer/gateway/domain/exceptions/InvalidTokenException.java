package io.github.mitix1.astramoneta.customer.gateway.domain.exceptions;

public class InvalidTokenException extends RuntimeException {
  public InvalidTokenException() {
    super("Token is invalid or has expired");
  }
}
