package co.mptc.ecommerce.payment.persistence.credithistory.adapter;

import co.mptc.ecommerce.order.domain.valueObject.CustomerId;
import co.mptc.ecommerce.payment.domain.entity.CreditHistory;
import co.mptc.ecommerce.payment.domain.port.output.repository.CreditHistoryRepository;
import co.mptc.ecommerce.payment.persistence.credithistory.entity.CreditHistoryEntity;
import co.mptc.ecommerce.payment.persistence.credithistory.mapper.CreditHistoryPersistenceMapper;
import co.mptc.ecommerce.payment.persistence.credithistory.repository.CreditHistoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CreditHistoryRepositoryAdapter implements CreditHistoryRepository {

    private final CreditHistoryJpaRepository creditHistoryJpaRepository;
    private final CreditHistoryPersistenceMapper creditHistoryPersistenceMapper;

    @Override
    public CreditHistory save(CreditHistory creditHistory) {
        CreditHistoryEntity entity = creditHistoryPersistenceMapper.creditHistoryToCreditHistoryEntity(creditHistory);
        return creditHistoryPersistenceMapper.creditHistoryEntityToCreditHistory(creditHistoryJpaRepository.save(entity));
    }

    /// @param customerId
    /// @return
    @Override
    public Optional<List<CreditHistory>> findByCustomerId(CustomerId customerId) {
        List<CreditHistory> creditHistories = creditHistoryJpaRepository.findByCustomerId(customerId.value())
                .stream()
                .map(creditHistoryPersistenceMapper::creditHistoryEntityToCreditHistory)
                .toList();
        return creditHistories.isEmpty() ? Optional.empty() : Optional.of(creditHistories);
    }
}