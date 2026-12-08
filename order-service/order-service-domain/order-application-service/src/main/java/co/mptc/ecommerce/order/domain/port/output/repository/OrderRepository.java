package co.mptc.ecommerce.order.domain.port.output.repository;

import co.mptc.ecommerce.order.domain.entity.Order;
import co.mptc.ecommerce.order.domain.valueObject.OrderId;

import java.util.Optional;

public interface OrderRepository {

    Order saveOrder(Order order);
    Optional<Order> findById(OrderId orderId);
}
