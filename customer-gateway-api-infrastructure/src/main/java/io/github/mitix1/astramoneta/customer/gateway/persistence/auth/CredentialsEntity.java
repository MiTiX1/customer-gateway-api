package io.github.mitix1.astramoneta.customer.gateway.persistence.auth;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Entity
@Table(name = "credentials")
public class CredentialsEntity {

  @Id
  private UUID id;

  @Column(nullable = false, unique = true)
  private UUID userId;

  @Column(nullable = false)
  private String passwordHash;

  @Column(nullable = false, updatable = false)
  private Instant createdAt;
}
