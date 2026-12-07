package co.mptc.ecommerce.order.domain.event.publisher;

import co.mptc.ecommerce.order.domain.event.DomainEvent;

public interface DomainEventPublisher<T extends DomainEvent>{

    void publish(T domainEvent);

}
