package co.mptc.ecommerce.rocketmq.model;

import lombok.Builder;

@Builder
public record PaymentRequestModel(
        String orderId,
        String customerId
) {
}
