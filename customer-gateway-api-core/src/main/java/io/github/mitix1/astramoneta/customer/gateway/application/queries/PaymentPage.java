package io.github.mitix1.astramoneta.customer.gateway.application.queries;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;

import java.util.List;

public record PaymentPage(
    List<Payment> content,
    int page,
    int size,
    long totalElements,
    int totalPages,
    boolean last
) {}
