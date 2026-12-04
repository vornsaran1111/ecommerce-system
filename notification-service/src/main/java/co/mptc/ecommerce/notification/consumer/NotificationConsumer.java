package co.mptc.ecommerce.notification.consumer;

import co.mptc.ecommerce.notification.dto.NotificationDto;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RocketMQMessageListener(
        topic = "ecommerce_notification",
        consumerGroup = "${spring.application.name}-group"
)
public class NotificationConsumer implements RocketMQListener<NotificationDto> {


    /// @param message
    @Override
    public void onMessage(NotificationDto message) {
        log.info("Received NotificationDto: {} = {}", message.getKey(), message.getMessage());
    }
}
