package com.market.datacollector.analytics.repository;

import com.market.datacollector.analytics.dto.OptionDataSummary;
import com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface NiftyOptionRepository extends JpaRepository<BankNiftyOptionHistoricalDataEntity, Long> {

    @Query(value = """
        SELECT
        option_type AS optionType,
        date_trunc('minute', (CURRENT_DATE + trade_time)::timestamp) AS tradeMinute,
        CAST(SUM(open_interest) AS NUMERIC) AS totalOpenInterest,
        CAST(MIN(underlying_value) AS NUMERIC) AS niftyValue
    FROM public.bank_nifty_option_historical_data
    WHERE expiry_date = :expiryDate
      AND trade_date = :tradeDate
    GROUP BY
        option_type,
        date_trunc('minute', (CURRENT_DATE + trade_time)::timestamp)
    ORDER BY tradeMinute,
        option_type DESC
        """, nativeQuery = true)
    List<OptionDataSummary> fetchOptionData(LocalDate expiryDate, LocalDate tradeDate);
}