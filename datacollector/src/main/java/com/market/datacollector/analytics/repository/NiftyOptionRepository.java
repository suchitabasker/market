package com.market.datacollector.analytics.repository;

import com.market.datacollector.analytics.dto.OptionDataSummaryDto;
import com.market.datacollector.analytics.dto.OptionDataTrendDto;
import com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface NiftyOptionRepository extends JpaRepository<BankNiftyOptionHistoricalDataEntity, Long> {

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


    @NativeQuery(value = """
        SELECT 
             trade_time, 
            (put_oi / call_oi) AS pcr, 
            (put_chg_oi / call_chg_oi) AS chg_pcr, 
            (call_total_buy - call_total_sell) AS call_total, 
            (put_total_buy - put_total_sell) AS put_total
        FROM (
            SELECT 
                call_data.uuid,  
                MIN(call_data.trade_time) AS trade_time, 
                SUM(call_data.open_interest) AS call_oi, 
                SUM(call_data.changein_open_interest) AS call_chg_oi, 
                SUM(call_data.total_buy_quantity) AS call_total_buy, 
                SUM(call_data.total_sell_quantity) AS call_total_sell, 
                SUM(put_data.open_interest) AS put_oi, 
                SUM(put_data.changein_open_interest) AS put_chg_oi, 
                SUM(put_data.total_buy_quantity) AS put_total_buy, 
                SUM(put_data.total_sell_quantity) AS put_total_sell
            FROM (
                SELECT *
                FROM bank_nifty_option_historical_data 
                WHERE trade_date = :tradeDate
                  AND option_type = 1
            ) AS call_data,
            (
                SELECT *
                FROM bank_nifty_option_historical_data 
                WHERE trade_date = :tradeDate
                  AND option_type = 2
            ) AS put_data
            WHERE call_data.uuid = put_data.uuid
              AND call_data.strike_price = put_data.strike_price
            GROUP BY call_data.uuid
            ORDER BY trade_time desc
            limit 1
        ) AS oi_trend
        """)
    List<OptionDataTrendDto> fetchOptionDataTrend(@Param("tradeDate") LocalDate tradeDate);
}