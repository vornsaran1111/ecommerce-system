package co.mptc.ecommerce.order.messaging.publisher;

import co.mptc.ecommerce.order.domain.event.OrderCreatedEvent;
import co.mptc.ecommerce.order.domain.port.output.publisher.OrderCreateMessagePublisher;
import co.mptc.ecommerce.rocketmq.model.PaymentOrderStatus;
import co.mptc.ecommerce.rocketmq.model.PaymentRequestModel;
import co.mptc.ecommerce.rocketmq.producer.RocketMQProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.common.message.MessageConst;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class OrderCreatedRocketMQPublisher implements OrderCreateMessagePublisher {

    private final RocketMQProducer rocketMQProducer;

    /// @param domainEvent
    @Override
    public void publish(OrderCreatedEvent domainEvent) {

        String orderId = domainEvent.getOrder().getId().value().toString();
        log.info("Publishing order created message to rocketMQ : {}", orderId);


        PaymentRequestModel paymentRequestModel = PaymentRequestModel.builder()
                .orderId(orderId)
                .customerId(domainEvent.getOrder().getCustomerId().value().toString())
                .price(domainEvent.getOrder().getPrice().amount())
                .paymentOrderStatus(PaymentOrderStatus.PENDING)
                .build();


        Message<PaymentRequestModel> message = MessageBuilder.withPayload(paymentRequestModel)
                .setHeader(MessageConst.PROPERTY_TAGS, "created")
                .setHeader(MessageConst.PROPERTY_KEYS, orderId)
                .build();

        rocketMQProducer.send("ecommerce_order", "created", message);
    }

}
