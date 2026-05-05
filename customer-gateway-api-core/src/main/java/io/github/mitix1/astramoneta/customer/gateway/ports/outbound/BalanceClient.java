package io.github.mitix1.astramoneta.customer.gateway.ports.outbound;

import java.math.BigDecimal;
import java.util.UUID;

public interface BalanceClient {
  BigDecimal getBalance(UUID accountId);
}
