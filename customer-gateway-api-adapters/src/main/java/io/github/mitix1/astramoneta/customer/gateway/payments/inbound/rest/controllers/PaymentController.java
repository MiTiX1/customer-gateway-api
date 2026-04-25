package io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.controllers;

import io.github.mitix1.astramoneta.customer.gateway.application.queries.GetPaymentsQuery;
import io.github.mitix1.astramoneta.customer.gateway.application.queries.PaymentPage;
import io.github.mitix1.astramoneta.customer.gateway.shared.inbound.rest.security.AuthenticatedUserProvider;
import io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.dtos.responses.CreatePaymentResponse;
import io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.dtos.responses.GetPaymentResponse;
import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreatePaymentCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;
import io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.dtos.requests.CreatePaymentRequest;
import io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.dtos.responses.PaymentsResponse;
import io.github.mitix1.astramoneta.customer.gateway.payments.inbound.rest.mappers.PaymentRestMapper;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.CreatePaymentUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.GetPaymentUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.GetPaymentsUseCase;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/payments")
@AllArgsConstructor
public class PaymentController {

    private final GetPaymentUseCase getPaymentUseCase;
    private final CreatePaymentUseCase createPaymentUseCase;
    private final GetPaymentsUseCase getPaymentsUseCase;
    private final AuthenticatedUserProvider authenticatedUserProvider;

    @GetMapping("/{id}")
    public ResponseEntity<GetPaymentResponse> getById(@PathVariable UUID id) {
        Payment payment = getPaymentUseCase.getById(id);
        return ResponseEntity.ok(PaymentRestMapper.toGetResponse(payment));
    }

    @PostMapping
    public ResponseEntity<CreatePaymentResponse> create(@Valid @RequestBody CreatePaymentRequest request) {
        UUID senderId = authenticatedUserProvider.getCurrentUserId();
        CreatePaymentCommand command = PaymentRestMapper.toCommand(request, senderId);
        Payment payment = createPaymentUseCase.create(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(PaymentRestMapper.toCreateResponse(payment));
    }

    @GetMapping
    public ResponseEntity<PaymentsResponse> getPayments(
        @RequestParam(defaultValue = "SENT") GetPaymentsQuery.QueryType type,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size
    ) {
        UUID userId = authenticatedUserProvider.getCurrentUserId();
        GetPaymentsQuery query = new GetPaymentsQuery(userId, type, page, size);
        PaymentPage paymentPage = getPaymentsUseCase.getPayments(query);
        return ResponseEntity.ok(PaymentRestMapper.toPaymentsResponse(paymentPage));
    }
}
