package com.market.datacollector.nse.repository.services;

import com.market.datacollector.nse.repository.entity.NSEIndexData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface NSEIndexDataRepository extends JpaRepository<NSEIndexData, Long> {

    NSEIndexData findByUuid(UUID uuid);

    Optional<NSEIndexData> findByIndexName(String indexName);

    @NativeQuery(value = """
    SELECT * FROM nse_index_data 
    WHERE index_name = :indexName
    ORDER BY trade_date DESC, trade_time DESC
    LIMIT 1
    """)
    Optional<NSEIndexData> findLatestNifty50Data(String indexName);
}