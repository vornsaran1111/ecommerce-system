package co.mptc.ecommerce.payment.messaging.listener;

import co.mptc.ecommerce.payment.domain.port.input.message.PaymentRequestMessageListener;
import co.mptc.ecommerce.payment.messaging.mapper.PaymentMessagingMapper;
import co.mptc.ecommerce.rocketmq.consumer.RocketMQConsumer;

import co.mptc.ecommerce.rocketmq.model.PaymentOrderStatus;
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
public class PaymentRequestRocketMQListener extends RocketMQConsumer<PaymentRequestModel> {

    private final PaymentRequestMessageListener paymentRequestMessageListener;
    private final PaymentMessagingMapper paymentMessagingMapper;

    protected PaymentRequestRocketMQListener(JsonMapper jsonMapper, PaymentRequestMessageListener paymentRequestMessageListener,
                                             PaymentMessagingMapper paymentMessagingMapper) {
        super(jsonMapper);
        this.paymentRequestMessageListener = paymentRequestMessageListener;
        this.paymentMessagingMapper = paymentMessagingMapper;
    }

    /// @param message
    @Override
    protected void handle(Message<PaymentRequestModel> message) {
        PaymentRequestModel paymentRequestModel = message.getPayload();
        log.info("Received PaymentRequestModel: {}", paymentRequestModel);

        if (paymentRequestModel.paymentOrderStatus() == PaymentOrderStatus.PENDING) {
            log.info("Start completed payment request with order id: {} ", paymentRequestModel.orderId());
            // TODO: start completePayment
            paymentRequestMessageListener.completePayment(
                    paymentMessagingMapper.toCreatePaymentCommand(paymentRequestModel)
            );

        } else if (paymentRequestModel.paymentOrderStatus() == PaymentOrderStatus.CANCELLED) {
            log.info("Cancel payment request with order ID: {} ", paymentRequestModel.orderId());

            // TODO: start cancelPayment
            paymentRequestMessageListener.cancelPayment(
                    paymentMessagingMapper.toCreatePaymentCommand(paymentRequestModel)
            );
        }
    }

}
