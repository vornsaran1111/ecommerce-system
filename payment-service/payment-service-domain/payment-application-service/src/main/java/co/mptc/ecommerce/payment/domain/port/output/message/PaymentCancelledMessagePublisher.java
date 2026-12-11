package co.mptc.ecommerce.payment.domain.port.output.message;

import co.mptc.ecommerce.order.domain.event.publisher.DomainEventPublisher;
import co.mptc.ecommerce.payment.domain.event.PaymentCancelledEvent;

public interface PaymentCancelledMessagePublisher extends DomainEventPublisher<PaymentCancelledEvent> {
}
