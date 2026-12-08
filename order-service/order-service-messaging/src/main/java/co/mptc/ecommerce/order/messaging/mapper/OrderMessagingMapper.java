package co.mptc.ecommerce.order.messaging.mapper;

import co.mptc.ecommerce.order.domain.dto.CancelOrderPaymentCommand;
import co.mptc.ecommerce.order.domain.dto.CompleteOrderPaymentCommand;
import co.mptc.ecommerce.rocketmq.model.PaymentResponseModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMessagingMapper {
    CompleteOrderPaymentCommand paymentResponseModelToCompleteOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel
    );

    CancelOrderPaymentCommand paymentResponseModelToCancelOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel
    );

}
