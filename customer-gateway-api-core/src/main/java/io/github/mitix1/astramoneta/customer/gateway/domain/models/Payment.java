package io.github.mitix1.astramoneta.customer.gateway.domain.models;

import io.github.mitix1.astramoneta.domains.PaymentStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Payment {

  private final UUID id;
  private final BigDecimal amount;
  private final String currency;
  private final UUID senderId;
  private final UUID recipientId;
  private final String description;
  private final PaymentStatus status;
  private final Instant createdAt;

  public static Payment create(
      BigDecimal amount,
      String currency,
      UUID senderId,
      UUID recipientId,
      String description
  ) {
    return Payment.builder()
        .id(UUID.randomUUID())
        .amount(amount)
        .currency(currency)
        .senderId(senderId)
        .recipientId(recipientId)
        .description(description)
        .status(PaymentStatus.PENDING)
        .createdAt(Instant.now())
        .build();
  }

  public static Payment rehydrate(
      UUID id,
      BigDecimal amount,
      String currency,
      UUID senderId,
      UUID recipientId,
      String description,
      PaymentStatus status,
      Instant createdAt
  ) {
    return Payment.builder()
        .id(id)
        .amount(amount)
        .currency(currency)
        .senderId(senderId)
        .recipientId(recipientId)
        .description(description)
        .status(status)
        .createdAt(createdAt)
        .build();
  }
}
