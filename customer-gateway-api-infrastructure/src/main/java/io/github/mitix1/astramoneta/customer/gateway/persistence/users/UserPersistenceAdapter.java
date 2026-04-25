package io.github.mitix1.astramoneta.customer.gateway.persistence.users;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.User;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserRepository {

  private final UserJpaRepository jpaRepository;

  @Override
  public User save(User user) {
    UserEntity entity = UserPersistenceMapper.toEntity(user);
    UserEntity saved = jpaRepository.save(entity);
    return UserPersistenceMapper.toDomain(saved);
  }

  @Override
  public Optional<User> findById(UUID id) {
    return jpaRepository.findById(id)
        .map(UserPersistenceMapper::toDomain);
  }

  @Override
  public boolean existsByEmail(String email) {
    return jpaRepository.existsByEmail(email);
  }

  @Override
  public boolean existsById(UUID id) {
    return jpaRepository.existsById(id);
  }
}
