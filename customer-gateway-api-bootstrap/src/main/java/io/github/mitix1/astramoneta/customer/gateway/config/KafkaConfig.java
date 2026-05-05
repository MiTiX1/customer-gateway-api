package io.github.mitix1.astramoneta.customer.gateway.config;

import io.github.mitix1.astramoneta.customer.gateway.kafka.AccountCreatedEventSerializer;
import io.github.mitix1.astramoneta.customer.gateway.kafka.PaymentCreatedEventSerializer;
import io.github.mitix1.astramoneta.events.accounts.AccountCreatedEvent;
import io.github.mitix1.astramoneta.events.payments.PaymentCreatedEvent;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConfig {

  @Value("${spring.kafka.bootstrap-servers}")
  private String bootstrapServers;


  @Bean
  public ProducerFactory<String, PaymentCreatedEvent> producerFactory() {
    Map<String, Object> config = new HashMap<>();
    config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
    config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
    config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, PaymentCreatedEventSerializer.class);
    return new DefaultKafkaProducerFactory<>(config);
  }

  @Bean
  public KafkaTemplate<String, PaymentCreatedEvent> kafkaTemplate(
      ProducerFactory<String, PaymentCreatedEvent> producerFactory
  ) {
    return new KafkaTemplate<>(producerFactory);
  }

  @Bean
  public ProducerFactory<String, AccountCreatedEvent> accountProducerFactory() {
    Map<String, Object> config = new HashMap<>();
    config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
    config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
    config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, AccountCreatedEventSerializer.class);
    return new DefaultKafkaProducerFactory<>(config);
  }

  @Bean
  public KafkaTemplate<String, AccountCreatedEvent> accountKafkaTemplate(
      ProducerFactory<String, AccountCreatedEvent> accountProducerFactory
  ) {
    return new KafkaTemplate<>(accountProducerFactory);
  }
}
