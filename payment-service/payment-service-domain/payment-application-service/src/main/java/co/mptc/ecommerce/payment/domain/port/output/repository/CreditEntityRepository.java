package co.mptc.ecommerce.payment.domain.port.output.repository;

import co.mptc.ecommerce.order.domain.valueObject.CustomerId;
import co.mptc.ecommerce.payment.domain.entity.CreditEntry;

import java.util.Optional;

public interface CreditEntityRepository {
    Optional<CreditEntry> findByCustomerId(CustomerId customerId);

    CreditEntry save(CreditEntry creditEntry);
}
