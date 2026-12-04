package co.mptc.ecommerce.notification.consumer;

import co.mptc.ecommerce.rocketmq.consumer.RocketMQConsumer;
import co.mptc.ecommerce.rocketmq.model.PaymentRequestModel;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Component
@Slf4j
@RocketMQMessageListener(
        topic = "ecommerce_order",
        consumerGroup = "${spring.application.name}-group"
)
public class NotificationV2Consumer extends RocketMQConsumer<PaymentRequestModel> {


    protected NotificationV2Consumer(JsonMapper jsonMapper) {
        super(jsonMapper);
    }

    /// @param message
    @Override
    protected void handle(Message<PaymentRequestModel> message) {

        log.info("NotificationV2Consumer receive message: {} = {}",
                message.getPayload().orderId(),
                message.getPayload().customerId());

    }
}
