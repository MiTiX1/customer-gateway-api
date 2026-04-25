package io.github.mitix1.astramoneta.customer.gateway.persistence.payments;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Entity
@Table(name = "payments")
public class PaymentEntity {

  @Id
  private UUID id;

  @Column(nullable = false, precision = 19, scale = 4)
  private BigDecimal amount;

  @Column(nullable = false, length = 3)
  private String currency;

  @Column(nullable = false)
  private UUID senderId;

  @Column(nullable = false)
  private UUID recipientId;

  @Column(length = 255)
  private String description;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private PaymentStatus status;

  @Column(nullable = false, updatable = false)
  private Instant createdAt;
}