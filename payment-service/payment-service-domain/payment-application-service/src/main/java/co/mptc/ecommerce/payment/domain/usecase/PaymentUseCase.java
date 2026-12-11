package co.mptc.ecommerce.payment.domain.usecase;

import co.mptc.ecommerce.payment.domain.dto.CreatePaymentCommand;
import co.mptc.ecommerce.payment.domain.entity.CreditEntry;
import co.mptc.ecommerce.payment.domain.entity.CreditHistory;
import co.mptc.ecommerce.payment.domain.entity.Payment;
import co.mptc.ecommerce.payment.domain.event.PaymentCancelledEvent;
import co.mptc.ecommerce.payment.domain.event.PaymentCompletedEvent;
import co.mptc.ecommerce.payment.domain.event.PaymentEvent;
import co.mptc.ecommerce.payment.domain.event.PaymentFailedEvent;
import co.mptc.ecommerce.payment.domain.exception.PaymentDomainException;
import co.mptc.ecommerce.payment.domain.mapper.PaymentDomainMapper;
import co.mptc.ecommerce.payment.domain.port.input.message.PaymentRequestMessageListener;
import co.mptc.ecommerce.payment.domain.port.output.message.PaymentCancelledMessagePublisher;
import co.mptc.ecommerce.payment.domain.port.output.message.PaymentCompletedMessagePublisher;
import co.mptc.ecommerce.payment.domain.port.output.message.PaymentFailedMessagePublisher;
import co.mptc.ecommerce.payment.domain.port.output.repository.CreditEntityRepository;
import co.mptc.ecommerce.payment.domain.port.output.repository.CreditHistoryRepository;
import co.mptc.ecommerce.payment.domain.port.output.repository.PaymentRepository;
import co.mptc.ecommerce.payment.domain.service.PaymentDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentUseCase implements PaymentRequestMessageListener {
    private final PaymentDomainService paymentDomainService;
    private final PaymentDomainMapper paymentDomainMapper;
    private final CreditEntityRepository creditEntryRepository;
    private final CreditHistoryRepository creditHistoryRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentCompletedMessagePublisher paymentCompletedMessagePublisher;
    private final PaymentCancelledMessagePublisher paymentCancelledMessagePublisher;
    private final PaymentFailedMessagePublisher paymentFailedMessagePublisher;

    /// @param createPaymentCommand
    @Override
    public void completePayment(CreatePaymentCommand createPaymentCommand) {
        log.info("Start completePayment use case with orderId: {}", createPaymentCommand.orderId());
        Payment payment = paymentDomainMapper.createPaymentCommandToPayment(createPaymentCommand);

        CreditEntry creditEntry = creditEntryRepository.findByCustomerId(payment.getCustomerId())
                .orElseThrow(() -> new PaymentDomainException("Credit entry not found for customer"));

        List<CreditHistory> creditHistories = creditHistoryRepository.findByCustomerId(payment.getCustomerId())
                .orElseThrow(() -> new PaymentDomainException("Credit history not found for customer"));

        creditHistories.forEach(creditHistory -> log.info("Credit {} history: {}",
                creditHistory.getTransactionType(),
                creditHistory.getAmount().amount()));

        List<String> failureMessages = new ArrayList<>();
        PaymentEvent paymentEvent = paymentDomainService.validateAndInitiatePayment(payment, creditEntry,
                creditHistories, failureMessages);
        log.info("Payment event: {}", paymentEvent);

        // start saving into database
        paymentRepository.savePayment(payment);
        if (failureMessages.isEmpty()) {
            creditEntryRepository.save(creditEntry);
            creditHistoryRepository.save(creditHistories.getLast());
        } else {
            log.warn("Payment FAILED for orderId {}: {}", createPaymentCommand.orderId(), failureMessages);
        }

        publishPaymentEvent(paymentEvent);
    }

    /// @param cancelPaymentCommand
    @Override
    public void cancelPayment(CreatePaymentCommand cancelPaymentCommand) {
        log.info("Start cancelPayment use case with orderId: {}", cancelPaymentCommand.orderId());
        Payment payment = paymentRepository.findByOrderId(cancelPaymentCommand.orderId())
                .orElseThrow(() -> new PaymentDomainException("Payment not found for orderId: " + cancelPaymentCommand.orderId()));

        CreditEntry creditEntry = creditEntryRepository.findByCustomerId(payment.getCustomerId())
                .orElseThrow(() -> new PaymentDomainException("Credit entry not found for customer"));

        List<CreditHistory> creditHistories = creditHistoryRepository.findByCustomerId(payment.getCustomerId())
                .orElseThrow(() -> new PaymentDomainException("Credit history not found for customer"));

        List<String> failureMessages = new ArrayList<>();

        PaymentEvent paymentEvent = paymentDomainService.validateAndCancelPayment(payment, creditEntry, creditHistories, failureMessages);
        log.info("Payment event: {}", paymentEvent);

        // start saving into database
        paymentRepository.savePayment(payment);
        if (failureMessages.isEmpty()) {
            creditEntryRepository.save(creditEntry);
            creditHistoryRepository.save(creditHistories.getLast());
        } else {
            log.warn("Payment cancel FAILED for orderId {}: {}", cancelPaymentCommand.orderId(), failureMessages);
        }

        publishPaymentEvent(paymentEvent);
    }

    private void publishPaymentEvent(PaymentEvent paymentEvent) {
        switch (paymentEvent) {
            case PaymentCompletedEvent event -> paymentCompletedMessagePublisher.publish(event);
            case PaymentCancelledEvent event -> paymentCancelledMessagePublisher.publish(event);
            case PaymentFailedEvent event -> paymentFailedMessagePublisher.publish(event);
            default -> throw new PaymentDomainException(
                    "Unknown payment event type: " + paymentEvent.getClass().getName());
        }
    }
}
