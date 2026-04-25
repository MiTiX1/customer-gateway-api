package io.github.mitix1.astramoneta.customer.gateway.persistence.payments;

import io.github.mitix1.astramoneta.customer.gateway.application.queries.PaymentPage;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class PaymentPersistenceAdapter implements PaymentRepository {

  private final PaymentJpaRepository jpaRepository;

  @Override
  public Payment save(Payment payment) {
    PaymentEntity entity = PaymentPersistenceMapper.toEntity(payment);
    PaymentEntity saved = jpaRepository.save(entity);
    return PaymentPersistenceMapper.toDomain(saved);
  }

  @Override
  public Optional<Payment> findById(UUID id) {
    return jpaRepository.findById(id)
        .map(PaymentPersistenceMapper::toDomain);
  }

  @Override
  public PaymentPage findBySenderId(UUID senderId, int page, int size) {
    Page<PaymentEntity> result = jpaRepository
        .findBySenderIdOrderByCreatedAtDesc(senderId, PageRequest.of(page, size));
    return toPaymentPage(result);
  }

  @Override
  public PaymentPage findByRecipientId(UUID recipientId, int page, int size) {
    Page<PaymentEntity> result = jpaRepository
        .findByRecipientIdOrderByCreatedAtDesc(recipientId, PageRequest.of(page, size));
    return toPaymentPage(result);
  }

  @Override
  public PaymentPage findBySenderIdOrRecipientId(UUID userId, int page, int size) {
    Page<PaymentEntity> result = jpaRepository
        .findBySenderIdOrRecipientIdOrderByCreatedAtDesc(userId, PageRequest.of(page, size));
    return toPaymentPage(result);
  }

  private PaymentPage toPaymentPage(Page<PaymentEntity> page) {
    List<Payment> payments = page.getContent()
        .stream()
        .map(PaymentPersistenceMapper::toDomain)
        .toList();

    return new PaymentPage(
        payments,
        page.getNumber(),
        page.getSize(),
        page.getTotalElements(),
        page.getTotalPages(),
        page.isLast()
    );
  }
}
