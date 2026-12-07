package co.mptc.ecommerce.payment.domain.mapper;

import co.mptc.ecommerce.payment.domain.dto.CreatePaymentCommand;
import co.mptc.ecommerce.payment.domain.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentDomainMapper {

    @Mapping(source = "orderId", target = "orderId.value")
    @Mapping(source = "customerId", target = "customerId.value")
    @Mapping(source = "price", target = "price.amount")
    @Mapping(source = "paymentId", target = "id.value")
    Payment createPaymentCommandToPayment(CreatePaymentCommand createPaymentCommand);
}
