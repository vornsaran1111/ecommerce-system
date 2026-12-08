package co.mptc.ecommerce.payment.persistence.creditentry.adapter;

import co.mptc.ecommerce.order.domain.valueObject.CustomerId;
import co.mptc.ecommerce.payment.domain.entity.CreditEntry;
import co.mptc.ecommerce.payment.domain.port.output.repository.CreditEntityRepository;
import co.mptc.ecommerce.payment.persistence.creditentry.entity.CreditEntryEntity;
import co.mptc.ecommerce.payment.persistence.creditentry.mapper.CreditEntryPersistenceMapper;
import co.mptc.ecommerce.payment.persistence.creditentry.repository.CreditEntryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Component
public class CreditEntryRepositoryAdapter implements CreditEntityRepository {

    private final CreditEntryJpaRepository creditEntryJpaRepository;
    private final CreditEntryPersistenceMapper creditEntryPersistenceMapper;

    public CreditEntryRepositoryAdapter(CreditEntryJpaRepository creditEntryJpaRepository,
                                     CreditEntryPersistenceMapper creditEntryPersistenceMapper) {
        this.creditEntryJpaRepository = creditEntryJpaRepository;
        this.creditEntryPersistenceMapper = creditEntryPersistenceMapper;
    }

    @Override
    public Optional<CreditEntry> findByCustomerId(CustomerId customerId) {
        return creditEntryJpaRepository
                .findByCustomerId(customerId.value())
                .map(creditEntryPersistenceMapper::creditEntryEntityToCreditEntry);
    }

    @Override
    public CreditEntry save(CreditEntry creditEntry) {
        return creditEntryPersistenceMapper
                .creditEntryEntityToCreditEntry(creditEntryJpaRepository
                        .save(creditEntryPersistenceMapper.creditEntryToCreditEntryEntity(creditEntry)));
    }
}