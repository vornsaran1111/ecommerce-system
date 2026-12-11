package co.mptc.ecommerce.order.persistence.adapter;

import co.mptc.ecommerce.order.domain.entity.Order;
import co.mptc.ecommerce.order.domain.port.output.repository.OrderRepository;
import co.mptc.ecommerce.order.domain.valueObject.OrderId;
import co.mptc.ecommerce.order.persistence.entity.OrderEntity;
import co.mptc.ecommerce.order.persistence.mapper.OrderPersistenceMapper;
import co.mptc.ecommerce.order.persistence.repository.OrderJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {

    private final OrderJpaRepository orderJpaRepository;
    private final OrderPersistenceMapper orderPersistenceMapper;

    /// @param order
    @Override
    public Order saveOrder(Order order) {

        // Map Order to OrderEntity
        OrderEntity orderEntity = orderPersistenceMapper.orderToOrderEntity(order);

        orderEntity.getOrderAddress().setOrder(orderEntity);
        orderEntity.getItems()
                .forEach(orderItemEntity -> orderItemEntity.setOrder(orderEntity));

        // Save into database
        OrderEntity savedOrderEntity = orderJpaRepository.save(orderEntity);
        // Map OrderEntity to Order
        return orderPersistenceMapper.orderEntityToOrder(savedOrderEntity);
    }

    /// @param orderId
    /// @return
    @Override
    public Optional<Order> findById(OrderId orderId) {
        return orderJpaRepository.findById(orderId.value())
                .map(orderPersistenceMapper::orderEntityToOrder);
    }
}
