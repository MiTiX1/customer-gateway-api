package io.github.mitix1.astramoneta.customer.gateway.domain.exceptions;

public class DuplicateAccountCurrencyException extends RuntimeException {
  public DuplicateAccountCurrencyException(String currency) {
    super("An account with currency " + currency + " already exists for this user");
  }
}
