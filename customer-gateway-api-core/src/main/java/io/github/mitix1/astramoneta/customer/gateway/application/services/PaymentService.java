package io.github.mitix1.astramoneta.customer.gateway.application.services;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreatePaymentCommand;
import io.github.mitix1.astramoneta.customer.gateway.application.queries.GetPaymentsQuery;
import io.github.mitix1.astramoneta.customer.gateway.application.queries.PaymentPage;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.PaymentNotFoundException;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.UserNotFoundException;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.CreatePaymentUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.GetPaymentUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.GetPaymentsUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.PaymentEventPublisher;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.PaymentRepository;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class PaymentService implements CreatePaymentUseCase, GetPaymentUseCase, GetPaymentsUseCase {

  private final PaymentRepository paymentRepository;
  private final UserRepository userRepository;
  private final PaymentEventPublisher paymentEventPublisher;

  @Override
  public Payment create(CreatePaymentCommand command) {
    if (!userRepository.existsById(command.senderId())) {
      throw new UserNotFoundException(command.senderId());
    }
    if (!userRepository.existsById(command.recipientId())) {
      throw new UserNotFoundException(command.recipientId());
    }

    Payment payment = Payment.create(
        command.amount(),
        command.currency(),
        command.senderId(),
        command.recipientId(),
        command.description()
    );

    Payment savedPayment = paymentRepository.save(payment);

    paymentEventPublisher.publishPaymentCreated(savedPayment);

    return savedPayment;
  }

  @Override
  public Payment getById(UUID id) {
    return paymentRepository.findById(id)
        .orElseThrow(() -> new PaymentNotFoundException(id));
  }

  @Override
  public PaymentPage getPayments(GetPaymentsQuery query) {
    if (!userRepository.existsById(query.userId())) {
      throw new UserNotFoundException(query.userId());
    }

    return switch (query.type()) {
      case SENT -> paymentRepository.findBySenderId(query.userId(), query.page(), query.size());
      case RECEIVED -> paymentRepository.findByRecipientId(query.userId(), query.page(), query.size());
      case ALL -> paymentRepository.findBySenderIdOrRecipientId(query.userId(), query.page(), query.size());
    };
  }
}
