package io.github.mitix1.astramoneta.customer.gateway.persistence.payments;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class PaymentPersistenceMapper {

  public static PaymentEntity toEntity(Payment payment) {
    return PaymentEntity.builder()
        .id(payment.getId())
        .amount(payment.getAmount())
        .currency(payment.getCurrency())
        .senderId(payment.getSenderId())
        .recipientId(payment.getRecipientId())
        .description(payment.getDescription())
        .status(payment.getStatus())
        .createdAt(payment.getCreatedAt())
        .build();
  }

  public static Payment toDomain(PaymentEntity entity) {
    return Payment.builder()
        .id(entity.getId())
        .amount(entity.getAmount())
        .currency(entity.getCurrency())
        .senderId(entity.getSenderId())
        .recipientId(entity.getRecipientId())
        .description(entity.getDescription())
        .status(entity.getStatus())
        .createdAt(entity.getCreatedAt())
        .build();
  }
}
