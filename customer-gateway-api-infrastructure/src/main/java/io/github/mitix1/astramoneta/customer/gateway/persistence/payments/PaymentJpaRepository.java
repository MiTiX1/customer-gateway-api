package io.github.mitix1.astramoneta.customer.gateway.persistence.payments;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface PaymentJpaRepository extends JpaRepository<PaymentEntity, UUID> {
  Page<PaymentEntity> findBySenderIdOrderByCreatedAtDesc(UUID senderId, Pageable pageable);

  Page<PaymentEntity> findByRecipientIdOrderByCreatedAtDesc(UUID recipientId, Pageable pageable);

  @Query("SELECT p FROM PaymentEntity p WHERE p.senderId = :userId OR p.recipientId = :userId ORDER BY p.createdAt DESC")
  Page<PaymentEntity> findBySenderIdOrRecipientIdOrderByCreatedAtDesc(@Param("userId") UUID userId, Pageable pageable);
}
