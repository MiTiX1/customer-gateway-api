package io.github.mitix1.astramoneta.customer.gateway.config;

import io.github.mitix1.astramoneta.customer.gateway.application.services.PaymentService;
import io.github.mitix1.astramoneta.customer.gateway.persistence.payments.PaymentJpaRepository;
import io.github.mitix1.astramoneta.customer.gateway.persistence.payments.PaymentPersistenceAdapter;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.PaymentEventPublisher;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.PaymentRepository;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Bean
    public PaymentService paymentService(
        PaymentRepository paymentRepository,
        UserRepository userRepository,
        PaymentEventPublisher paymentEventPublisher
    ) {
        return new PaymentService(paymentRepository, userRepository, paymentEventPublisher);
    }

    @Bean
    public PaymentPersistenceAdapter paymentRepository(PaymentJpaRepository jpaRepository) {
        return new PaymentPersistenceAdapter(jpaRepository);
    }
}
