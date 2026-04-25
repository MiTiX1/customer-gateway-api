package io.github.mitix1.astramoneta.customer.gateway.persistence.users;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.User;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class UserPersistenceMapper {

  public static UserEntity toEntity(User user) {
    return UserEntity.builder()
        .id(user.getId())
        .firstName(user.getFirstName())
        .lastName(user.getLastName())
        .email(user.getEmail())
        .phoneNumber(user.getPhoneNumber())
        .status(user.getStatus())
        .createdAt(user.getCreatedAt())
        .build();
  }

  public static User toDomain(UserEntity entity) {
    return User.rehydrate(
        entity.getId(),
        entity.getFirstName(),
        entity.getLastName(),
        entity.getEmail(),
        entity.getPhoneNumber(),
        entity.getStatus(),
        entity.getCreatedAt()
    );
  }
}
