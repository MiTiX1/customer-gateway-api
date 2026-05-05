package io.github.mitix1.astramoneta.customer.gateway.persistence.accounts;

import io.github.mitix1.astramoneta.domains.AccountCurrency;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Entity
@Table(name = "accounts")
public class AccountEntity {

  @Id
  private UUID id;

  @Column(nullable = false)
  private UUID userId;

  @Column(nullable = false, length = 255)
  private String name;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 3)
  private AccountCurrency currency;

  @Column(nullable = false, updatable = false)
  private Instant createdAt;
}
