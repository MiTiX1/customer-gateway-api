package io.github.mitix1.astramoneta.customer.gateway.http;

import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.BalanceClient;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PaymentEngineBalanceClient implements BalanceClient {

  private static final Logger log = LoggerFactory.getLogger(PaymentEngineBalanceClient.class);

  private final RestClient restClient;

  @Value("${payment-engine.base-url}")
  private String paymentEngineBaseUrl;

  @Override
  public BigDecimal getBalance(UUID accountId) {
    try {
      BalanceResponse response = restClient.get()
          .uri(paymentEngineBaseUrl + "/internal/accounts/{id}/balance", accountId)
          .retrieve()
          .body(BalanceResponse.class);
      return response != null ? response.balance() : BigDecimal.ZERO;
    } catch (Exception e) {
      log.error("Failed to fetch balance for accountId={}", accountId, e);
      return BigDecimal.ZERO;
    }
  }

  private record BalanceResponse(BigDecimal balance) {}
}
