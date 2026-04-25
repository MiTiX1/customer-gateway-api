package io.github.mitix1.astramoneta.customer.gateway.application.services;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreatePaymentCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.PaymentNotFoundException;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Payment;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.PaymentStatus;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.PaymentRepository;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

  @Mock
  private PaymentRepository paymentRepository;
  @Mock
  private UserRepository userRepository;
  private PaymentService paymentService;

  @BeforeEach
  void setUp() {
    paymentService = new PaymentService(paymentRepository, userRepository);
  }

  @Test
  void shouldReturnPayment_whenPaymentExists() {
    UUID id = UUID.randomUUID();
    Payment payment = mock(Payment.class);

    when(paymentRepository.findById(id)).thenReturn(Optional.of(payment));

    Payment result = paymentService.getById(id);

    assertEquals(payment, result);
    verify(paymentRepository).findById(id);
  }

  @Test
  void shouldThrowException_whenPaymentNotFound() {
    UUID id = UUID.randomUUID();

    when(paymentRepository.findById(id)).thenReturn(Optional.empty());

    assertThrows(PaymentNotFoundException.class, () -> {
      paymentService.getById(id);
    });

    verify(paymentRepository).findById(id);
  }

  @Test
  void create_shouldReturnPaymentWithCorrectFields() {
    CreatePaymentCommand command = new CreatePaymentCommand(
        new BigDecimal("100.00"),
        "EUR",
        UUID.randomUUID(),
        UUID.randomUUID(),
        "Test payment"
    );

    when(paymentRepository.save(any(Payment.class)))
        .thenAnswer(inv -> inv.getArgument(0));

    Payment payment = paymentService.create(command);

    assertThat(payment).isNotNull();
    assertThat(payment.getId()).isNotNull();
    assertThat(payment.getStatus()).isEqualTo(PaymentStatus.PENDING);
    assertThat(payment.getCreatedAt()).isNotNull();
    assertThat(payment.getAmount()).isEqualByComparingTo(command.amount());
    assertThat(payment.getCurrency()).isEqualTo(command.currency());
    assertThat(payment.getSenderId()).isEqualTo(command.senderId());
    assertThat(payment.getRecipientId()).isEqualTo(command.recipientId());
    assertThat(payment.getDescription()).isEqualTo(command.description());
    verify(paymentRepository).save(any(Payment.class));
  }
}
