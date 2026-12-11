package co.mptc.ecommerce.payment.persistence.payment.adapter;

import co.mptc.ecommerce.payment.domain.entity.Payment;
import co.mptc.ecommerce.payment.domain.port.output.repository.PaymentRepository;
import co.mptc.ecommerce.payment.persistence.payment.entity.PaymentEntity;
import co.mptc.ecommerce.payment.persistence.payment.mapper.PaymentPersistenceMapper;
import co.mptc.ecommerce.payment.persistence.payment.repository.PaymentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class PaymentRepositoryAdapter implements PaymentRepository {

    private final PaymentJpaRepository paymentJpaRepository;
    private final PaymentPersistenceMapper paymentPersistenceMapper;

    @Override
    public Payment savePayment(Payment payment) {
        PaymentEntity paymentEntity = paymentPersistenceMapper.paymentToPaymentEntity(payment);
        PaymentEntity savePaymentEntity = paymentJpaRepository.save(paymentEntity);
        return paymentPersistenceMapper.paymentEntityToPayment(savePaymentEntity);
    }

    /// @param orderId
    /// @return
    @Override
    public Optional<Payment> findByOrderId(UUID orderId) {
        return paymentJpaRepository.findByOrderId(orderId)
                .map(paymentPersistenceMapper::paymentEntityToPayment);
    }
}