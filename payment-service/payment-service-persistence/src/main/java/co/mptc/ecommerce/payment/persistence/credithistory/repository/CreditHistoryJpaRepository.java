package co.mptc.ecommerce.payment.persistence.credithistory.repository;

import co.mptc.ecommerce.payment.persistence.credithistory.entity.CreditHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CreditHistoryJpaRepository extends JpaRepository<CreditHistoryEntity, UUID> {
}