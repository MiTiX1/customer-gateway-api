package io.github.mitix1.astramoneta.customer.gateway.domain.models;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder(access = AccessLevel.PACKAGE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class User {

  private final UUID id;
  private final String firstName;
  private final String lastName;
  private final String email;
  private final String phoneNumber;
  private UserStatus status;
  private final Instant createdAt;

  public static User create(
      String firstName,
      String lastName,
      String email,
      String phoneNumber
  ) {
    return User.builder()
        .id(UUID.randomUUID())
        .firstName(firstName)
        .lastName(lastName)
        .email(email)
        .phoneNumber(phoneNumber)
        .status(UserStatus.ACTIVE)
        .createdAt(Instant.now())
        .build();
  }

  public static User rehydrate(
      UUID id,
      String firstName,
      String lastName,
      String email,
      String phoneNumber,
      UserStatus status,
      Instant createdAt
  ) {
    return User.builder()
        .id(id)
        .firstName(firstName)
        .lastName(lastName)
        .email(email)
        .phoneNumber(phoneNumber)
        .status(status)
        .createdAt(createdAt)
        .build();
  }
}
