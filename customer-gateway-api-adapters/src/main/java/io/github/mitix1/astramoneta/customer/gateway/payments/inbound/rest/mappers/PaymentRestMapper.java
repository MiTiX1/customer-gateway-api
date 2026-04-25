package io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.mappers;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreatePaymentCommand;
import io.github.mitix1.astramoneta.customer.gateway.application.queries.PaymentPage;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;
import io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.dtos.requests.CreatePaymentRequest;
import io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.dtos.responses.CreatePaymentResponse;
import io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.dtos.responses.GetPaymentResponse;
import io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.dtos.responses.PaymentsResponse;

import java.util.List;
import java.util.UUID;

public class PaymentRestMapper {

    private PaymentRestMapper() {}

    public static CreatePaymentCommand toCommand(CreatePaymentRequest request, UUID senderId) {
        return new CreatePaymentCommand(
            request.amount(),
            request.currency(),
            senderId,
            request.recipientId(),
            request.description()
        );
    }

    public static GetPaymentResponse toGetResponse(Payment payment) {
        return new GetPaymentResponse(
                payment.getId(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getSenderId(),
                payment.getRecipientId(),
                payment.getDescription(),
                payment.getStatus().name(),
                payment.getCreatedAt()
        );
    }

    public static CreatePaymentResponse toCreateResponse(Payment payment) {
        return new CreatePaymentResponse(
                payment.getId(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getSenderId(),
                payment.getRecipientId(),
                payment.getDescription(),
                payment.getStatus().name(),
                payment.getCreatedAt()
        );
    }

    public static PaymentsResponse toPaymentsResponse(PaymentPage paymentPage) {
        List<GetPaymentResponse> content = paymentPage.content()
            .stream()
            .map(PaymentRestMapper::toGetResponse)
            .toList();

        return new PaymentsResponse(
            content,
            paymentPage.page(),
            paymentPage.size(),
            paymentPage.totalElements(),
            paymentPage.totalPages(),
            paymentPage.last()
        );
    }
}
