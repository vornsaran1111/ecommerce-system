package co.mptc.ecommerce.payment.messaging.mapper;

import co.mptc.ecommerce.payment.domain.dto.CreatePaymentCommand;
import co.mptc.ecommerce.payment.domain.event.PaymentCancelledEvent;
import co.mptc.ecommerce.payment.domain.event.PaymentCompletedEvent;
import co.mptc.ecommerce.payment.domain.event.PaymentFailedEvent;
import co.mptc.ecommerce.rocketmq.model.PaymentRequestModel;
import co.mptc.ecommerce.rocketmq.model.PaymentResponseModel;
import co.mptc.ecommerce.rocketmq.model.PaymentStatus;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMessagingMapper {
    CreatePaymentCommand toCreatePaymentCommand(PaymentRequestModel paymentRequestModel);


    default PaymentResponseModel toPaymentResponseModel(PaymentCompletedEvent  domainEvent) {
        return PaymentResponseModel.builder()
                .paymentId(domainEvent.getPayment().getId().value().toString())
                .orderId(domainEvent.getPayment().getOrderId().value().toString())
                .customerId(domainEvent.getPayment().getCustomerId().value().toString())
                .price(domainEvent.getPayment().getPrice().amount())
                .paymentStatus(PaymentStatus.valueOf(domainEvent.getPayment().getPaymentStatus().name()))
                .createdAt(domainEvent.getPayment().getCreatedAt().toInstant())
                .failureMessages(domainEvent.getFailureMessages())
                .build();

    }
    default PaymentResponseModel toPaymentResponseModel(PaymentCancelledEvent domainEvent) {
        return PaymentResponseModel.builder()
                .paymentId(domainEvent.getPayment().getId().value().toString())
                .orderId(domainEvent.getPayment().getOrderId().value().toString())
                .customerId(domainEvent.getPayment().getCustomerId().value().toString())
                .price(domainEvent.getPayment().getPrice().amount())
                .paymentStatus(PaymentStatus.valueOf(domainEvent.getPayment().getPaymentStatus().name()))
                .createdAt(domainEvent.getPayment().getCreatedAt().toInstant())
                .failureMessages(domainEvent.getFailureMessages())
                .build();

    }

    default PaymentResponseModel toPaymentResponseModel(PaymentFailedEvent domainEvent) {
        return PaymentResponseModel.builder()
                .paymentId(domainEvent.getPayment().getId().value().toString())
                .orderId(domainEvent.getPayment().getOrderId().value().toString())
                .customerId(domainEvent.getPayment().getCustomerId().value().toString())
                .price(domainEvent.getPayment().getPrice().amount())
                .paymentStatus(PaymentStatus.valueOf(domainEvent.getPayment().getPaymentStatus().name()))
                .createdAt(domainEvent.getPayment().getCreatedAt().toInstant())
                .failureMessages(domainEvent.getFailureMessages())
                .build();

    }
}
