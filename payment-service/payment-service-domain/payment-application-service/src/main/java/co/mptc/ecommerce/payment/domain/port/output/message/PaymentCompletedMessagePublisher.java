package co.mptc.ecommerce.payment.domain.port.output.message;

import co.mptc.ecommerce.order.domain.event.publisher.DomainEventPublisher;
import co.mptc.ecommerce.payment.domain.event.PaymentCompletedEvent;

public interface PaymentCompletedMessagePublisher extends DomainEventPublisher<PaymentCompletedEvent> {
}
