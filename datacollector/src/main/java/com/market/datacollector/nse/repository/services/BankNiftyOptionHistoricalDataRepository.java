package com.market.datacollector.nse.repository.services;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface BankNiftyOptionHistoricalDataRepository extends JpaRepository<com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity, Long> {

    List<com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity> findByStrikePriceAndExpiryDate(BigDecimal strikePrice, LocalDate expiryDate);

}
