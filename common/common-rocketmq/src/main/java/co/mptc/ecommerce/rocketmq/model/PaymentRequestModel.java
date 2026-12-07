package co.mptc.ecommerce.rocketmq.model;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record PaymentRequestModel(
        String orderId,
        String customerId,
        BigDecimal price,
        PaymentOrderStatus paymentOrderStatus
) {
}
