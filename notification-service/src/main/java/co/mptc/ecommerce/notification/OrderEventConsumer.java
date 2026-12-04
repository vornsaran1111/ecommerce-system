package co.mptc.ecommerce.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderEventConsumer {

    @KafkaListener(topics = "order-event-topic", groupId = "${spring.application.name}")
    public void  listen(String payload){
        IO.print("OrderEventConsumer Started");
        IO.print("OrderEvent payload:  " + payload);

    }
}
