package io.github.mitix1.astramoneta.customer.gateway.kafka;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.PaymentEventPublisher;
import io.github.mitix1.astramoneta.events.payments.PaymentCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class KafkaPaymentEventPublisher implements PaymentEventPublisher {

  private static final Logger log = LoggerFactory.getLogger(KafkaPaymentEventPublisher.class);

  private final KafkaTemplate<String, PaymentCreatedEvent> kafkaTemplate;

  @Value("${kafka.topics.payment-created}")
  private String paymentCreatedTopic;

  @Override
  public void publishPaymentCreated(Payment payment) {
    PaymentCreatedEvent event = new PaymentCreatedEvent(
        UUID.randomUUID(),
        payment.getId(),
        payment.getSenderId(),
        payment.getRecipientId(),
        payment.getAmount(),
        payment.getCurrency(),
        payment.getDescription(),
        payment.getCreatedAt()
    );

    kafkaTemplate.send(paymentCreatedTopic, payment.getId().toString(), event)
        .whenComplete((result, ex) -> {
          if (ex != null) {
            log.error("Failed to publish PaymentCreatedEvent for paymentId={}",
                payment.getId(), ex);
          } else {
            log.info("Published PaymentCreatedEvent for paymentId={} topic={} partition={} offset={}",
                payment.getId(),
                result.getRecordMetadata().topic(),
                result.getRecordMetadata().partition(),
                result.getRecordMetadata().offset()
            );
          }
        });
  }
}
