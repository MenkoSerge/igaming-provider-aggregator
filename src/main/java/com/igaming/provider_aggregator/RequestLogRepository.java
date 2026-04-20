package com.igaming.provider_aggregator;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RequestLogRepository
        extends JpaRepository<RequestLogEntity, Long> {

    List<RequestLogEntity> findByProviderName(String providerName);

    List<RequestLogEntity> findByUserId(String userId);

    List<RequestLogEntity> findByOperationType(String operationType);
}
