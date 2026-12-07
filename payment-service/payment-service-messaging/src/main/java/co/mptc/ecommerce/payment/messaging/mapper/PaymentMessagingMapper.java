package co.mptc.ecommerce.payment.messaging.mapper;

import co.mptc.ecommerce.payment.domain.dto.CreatePaymentCommand;
import co.mptc.ecommerce.rocketmq.model.PaymentRequestModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMessagingMapper {
    CreatePaymentCommand toCreatePaymentCommand(PaymentRequestModel paymentRequestModel);
}
