package io.github.mitix1.astramoneta.customer.gateway.kafka;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.AccountEventPublisher;
import io.github.mitix1.astramoneta.events.accounts.AccountCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class KafkaAccountEventPublisher implements AccountEventPublisher {

  private static final Logger log = LoggerFactory.getLogger(KafkaAccountEventPublisher.class);

  private final KafkaTemplate<String, AccountCreatedEvent> kafkaTemplate;

  @Value("${kafka.topics.account-created}")
  private String accountCreatedTopic;

  @Override
  public void publishAccountCreated(Account account) {
    AccountCreatedEvent event = new AccountCreatedEvent(
        UUID.randomUUID(),
        account.getId(),
        account.getUserId(),
        account.getCurrency().name(),
        new BigDecimal("1000.00"),
        Instant.now()
    );

    kafkaTemplate.send(accountCreatedTopic, account.getId().toString(), event)
        .whenComplete((result, ex) -> {
          if (ex != null) {
            log.error("Failed to publish AccountCreatedEvent for accountId={}",
                account.getId(), ex);
          } else {
            log.info("Published AccountCreatedEvent for accountId={}",
                account.getId());
          }
        });
  }
}
