package io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.dtos.responses;

import java.util.List;

public record PaymentsResponse(
    List<GetPaymentResponse> content,
    int page,
    int size,
    long totalElements,
    int totalPages,
    boolean last
) {}
