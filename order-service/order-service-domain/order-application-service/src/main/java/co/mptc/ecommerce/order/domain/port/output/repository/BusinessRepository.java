package co.mptc.ecommerce.order.domain.port.output.repository;

import co.mptc.ecommerce.order.domain.entity.Business;

import java.util.Optional;

public interface BusinessRepository {
    Optional<Business> findBusiness(Business business);
}
