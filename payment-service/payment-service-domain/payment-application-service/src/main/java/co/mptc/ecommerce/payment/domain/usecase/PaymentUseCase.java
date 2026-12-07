package co.mptc.ecommerce.payment.domain.usecase;

import co.mptc.ecommerce.payment.domain.dto.CreatePaymentCommand;
import co.mptc.ecommerce.payment.domain.port.input.message.PaymentRequestMessageListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentUseCase implements PaymentRequestMessageListener {
    /// @param createPaymentCommand
    @Override
    public void completePayment(CreatePaymentCommand createPaymentCommand) {
        log.info("Start completePayment use case with orderId: {}", createPaymentCommand.orderId());
    }

    /// @param cancelPaymentCommand
    @Override
    public void cancelPayment(CreatePaymentCommand cancelPaymentCommand) {
        log.info("Start cancelPayment use case with orderId: {}", cancelPaymentCommand.orderId());
    }
}
