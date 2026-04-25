package io.github.mitix1.astramoneta.customer.gateway.application.queries;

import java.util.UUID;

public record GetPaymentsQuery(
    UUID userId,
    QueryType type,
    int page,
    int size
) {
  public enum QueryType {
    SENT,
    RECEIVED,
    ALL
  }
}
