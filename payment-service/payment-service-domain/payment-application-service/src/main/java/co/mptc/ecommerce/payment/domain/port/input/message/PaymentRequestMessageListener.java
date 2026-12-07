package co.mptc.ecommerce.payment.domain.port.input.message;

import co.mptc.ecommerce.payment.domain.dto.CreatePaymentCommand;

public interface PaymentRequestMessageListener {

    void completePayment(CreatePaymentCommand createPaymentCommand);

    void cancelPayment(CreatePaymentCommand cancelPaymentCommand);
}
