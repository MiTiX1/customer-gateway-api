package io.github.mitix1.astramoneta.customer.gateway.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.github.mitix1.astramoneta.events.payments.PaymentCreatedEvent;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Serializer;

public class PaymentCreatedEventSerializer implements Serializer<PaymentCreatedEvent> {

  private final ObjectMapper objectMapper = new ObjectMapper()
      .registerModule(new JavaTimeModule());

  @Override
  public byte[] serialize(String topic, PaymentCreatedEvent event) {
    if (event == null) return null;
    try {
      return objectMapper.writeValueAsBytes(event);
    } catch (Exception e) {
      throw new SerializationException("Failed to serialize PaymentCreatedEvent", e);
    }
  }
}
