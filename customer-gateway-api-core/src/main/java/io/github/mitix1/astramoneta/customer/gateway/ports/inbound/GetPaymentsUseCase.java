package io.github.mitix1.astramoneta.customer.gateway.ports.inbound;

import io.github.mitix1.astramoneta.customer.gateway.application.queries.GetPaymentsQuery;
import io.github.mitix1.astramoneta.customer.gateway.application.queries.PaymentPage;

public interface GetPaymentsUseCase {
  PaymentPage getPayments(GetPaymentsQuery query);
}
