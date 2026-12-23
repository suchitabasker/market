package com.market.datacollector.analytics.repository;

import com.market.datacollector.analytics.dto.OptionDataSummary;
import com.market.datacollector.analytics.dto.OptionDataSummaryDto;
import com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    @NativeQuery(value = """
        SELECT option_type,
            SUM(open_interest) AS total_open_interest,
            max(trade_time) AS trade_time_minute,
            sum(changein_open_interest) AS changein_open_interest
        FROM bank_nifty_option_historical_data
        WHERE identifier LIKE 'OPTIDXNIFTY%'
            AND trade_date = :tradeDate
            AND expiry_date = :expiryDate
            AND UUID = (select uuid from bank_nifty_option_historical_data order by trade_date desc, trade_time desc limit 1)
            AND strike_price between (:strikePrice - 250) and (:strikePrice + 250)
        GROUP BY option_type
        ORDER BY trade_time_minute DESC, option_type
        limit 2
        """)
    List<OptionDataSummaryDto> findOptionDataByTradeAndExpiryDate(@Param("tradeDate") LocalDate tradeDate, @Param("expiryDate") LocalDate expiryDate, int strikePrice);

}