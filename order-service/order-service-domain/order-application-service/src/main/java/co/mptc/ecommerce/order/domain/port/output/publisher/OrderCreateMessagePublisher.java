package co.mptc.ecommerce.order.domain.port.output.publisher;

import co.mptc.ecommerce.order.domain.event.OrderCreatedEvent;
import co.mptc.ecommerce.order.domain.event.publisher.DomainEventPublisher;

public interface OrderCreateMessagePublisher extends DomainEventPublisher<OrderCreatedEvent> {

}
