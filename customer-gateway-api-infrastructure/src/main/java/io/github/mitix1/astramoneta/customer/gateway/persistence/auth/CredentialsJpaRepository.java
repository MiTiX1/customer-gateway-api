package io.github.mitix1.astramoneta.customer.gateway.persistence.auth;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface CredentialsJpaRepository extends JpaRepository<CredentialsEntity, UUID> {
  Optional<CredentialsEntity> findByUserId(UUID userId);

  @Query("SELECT c FROM CredentialsEntity c JOIN UserEntity u ON c.userId = u.id WHERE u.email = :email")
  Optional<CredentialsEntity> findByUserEmail(@Param("email") String email);
}
