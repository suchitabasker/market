package com.market.datacollector.nse.repository.services;

import com.market.datacollector.nse.repository.entity.NSEIndexData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface NSEIndexDataRepository extends JpaRepository<NSEIndexData, Long> {

    NSEIndexData findByUuid(UUID uuid);

    Optional<NSEIndexData> findByIndexName(String indexName);
}