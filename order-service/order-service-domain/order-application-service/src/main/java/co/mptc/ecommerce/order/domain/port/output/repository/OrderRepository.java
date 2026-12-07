package co.mptc.ecommerce.order.domain.port.output.repository;

import co.mptc.ecommerce.order.domain.entity.Order;

public interface OrderRepository {

    Order saveOrder(Order order);
}
