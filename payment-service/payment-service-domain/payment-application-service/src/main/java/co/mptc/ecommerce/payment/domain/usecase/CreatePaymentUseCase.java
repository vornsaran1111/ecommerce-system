//package co.mptc.ecommerce.payment.domain.usecase;
//
//import co.mptc.ecommerce.payment.domain.dto.CreatePaymentCommand;
//import co.mptc.ecommerce.payment.domain.dto.CreatePaymentResult;
//import co.mptc.ecommerce.payment.domain.entity.CreditEntry;
//import co.mptc.ecommerce.payment.domain.entity.CreditHistory;
//import co.mptc.ecommerce.payment.domain.entity.Payment;
//import co.mptc.ecommerce.payment.domain.event.PaymentEvent;
//import co.mptc.ecommerce.payment.domain.exception.PaymentDomainException;
//import co.mptc.ecommerce.payment.domain.mapper.PaymentDomainMapper;
//import co.mptc.ecommerce.payment.domain.port.output.repository.CreditEntityRepository;
//import co.mptc.ecommerce.payment.domain.port.output.repository.CreditHistoryRepository;
//import co.mptc.ecommerce.payment.domain.port.output.repository.PaymentRepository;
//import co.mptc.ecommerce.payment.domain.service.PaymentDomainService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Component;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Component
//@RequiredArgsConstructor
//@Slf4j
//public class CreatePaymentUseCase {
//
//    private final PaymentDomainService paymentDomainService;
//    private final PaymentRepository paymentRepository;
//    private final PaymentDomainMapper paymentDomainMapper;
//    private final CreditEntityRepository creditEntityRepository;
//    private final CreditHistoryRepository creditHistoryRepository;
//
//    @Transactional
//    public CreatePaymentResult execute(CreatePaymentCommand createPaymentCommand) {
//        log.info("executing CreatePaymentUseCase: {}", createPaymentCommand);
//
//        //1. convert input object by map-struct
//        Payment payment = paymentDomainMapper.createPaymentCommandToPayment(createPaymentCommand);
//
//        //2. load customer credit
//        CreditEntry creditEntry = creditEntityRepository.findByCustomerId(payment.getCustomerId());
//        if (creditEntry == null) {
//            throw new PaymentDomainException("Could not find credit entry for customer: "
//                    + payment.getCustomerId().value());
//        }
//
//        //3. load credit history (mutable list: the domain service appends the new row)
//        List<CreditHistory> creditHistories = new ArrayList<>(
//                creditHistoryRepository.findByCustomerId(payment.getCustomerId())
//                        .orElseThrow(() -> new PaymentDomainException(
//                                "Could not find credit history for customer: "
//                                        + payment.getCustomerId().value())));
//        int historySizeBefore = creditHistories.size();
//
//        //4. domain logic (validate -> initialize -> subtract credit -> COMPLETED/FAILED)
//        List<String> failureMessages = new ArrayList<>();
//        PaymentEvent paymentEvent = paymentDomainService.validateAndInitiatePayment(
//                payment, creditEntry, creditHistories, failureMessages);
//
//        //5. save
//        Payment savedPayment = paymentRepository.savePayment(payment);
//        if (savedPayment == null) {
//            throw new PaymentDomainException("Could not save payment into Database");
//        }
//        //credit was only touched when the domain service appended a new history row
//        if (creditHistories.size() > historySizeBefore) {
//            creditEntityRepository.save(creditEntry);
//            creditHistoryRepository.save(creditHistories.get(creditHistories.size() - 1));
//        }
//
//        log.info("Payment {} ended with status {} for customer {}, failure messages: {}",
//                savedPayment.getId().value(),
//                savedPayment.getPaymentStatus(),
//                payment.getCustomerId().value(),
//                paymentEvent.getFailureMessages());
//
//        return new CreatePaymentResult(savedPayment.getId().value(), savedPayment.getPaymentStatus());
//    }
//}
